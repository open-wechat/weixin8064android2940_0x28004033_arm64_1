package org.chromium.base.task;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.base.task.AsyncTask;
import org.chromium.build.BuildConfig;

/* loaded from: classes11.dex */
class ChromeThreadPoolExecutor extends ThreadPoolExecutor {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final int KEEP_ALIVE_SECONDS = 30;
    private static final int MAXIMUM_POOL_SIZE;
    private static final int RUNNABLE_WARNING_COUNT = 32;
    private static final BlockingQueue<Runnable> sPoolWorkQueue;
    private static final ThreadFactory sThreadFactory;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        MAXIMUM_POOL_SIZE = (iAvailableProcessors * 2) + 1;
        sThreadFactory = new ThreadFactory() { // from class: org.chromium.base.task.ChromeThreadPoolExecutor.1
            private final AtomicInteger mCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "CrAsyncTask #" + this.mCount.getAndIncrement());
            }
        };
        sPoolWorkQueue = new ArrayBlockingQueue(128);
    }

    public ChromeThreadPoolExecutor() {
        this(CORE_POOL_SIZE, MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, sPoolWorkQueue, sThreadFactory);
    }

    private String findClassNamesWithTooManyRunnables(Map<String, Integer> map) {
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue().intValue() > 32) {
                sb6.append(entry.getKey());
                sb6.append(' ');
            }
        }
        return sb6.length() == 0 ? "NO CLASSES FOUND" : sb6.toString();
    }

    private static String getClassName(Runnable runnable) throws NoSuchFieldException, SecurityException {
        Class blamedClass;
        Class cls = runnable.getClass();
        try {
        } catch (IllegalAccessException e16) {
            if (BuildConfig.ENABLE_ASSERTS) {
                throw new RuntimeException(e16);
            }
        } catch (NoSuchFieldException e17) {
            if (BuildConfig.ENABLE_ASSERTS) {
                throw new RuntimeException(e17);
            }
        }
        if (cls != AsyncTask.NamedFutureTask.class) {
            if (cls.getEnclosingClass() == android.os.AsyncTask.class) {
                Field declaredField = cls.getDeclaredField("this$0");
                declaredField.setAccessible(true);
                blamedClass = declaredField.get(runnable).getClass();
            }
            return cls.getName();
        }
        blamedClass = ((AsyncTask.NamedFutureTask) runnable).getBlamedClass();
        cls = blamedClass;
        return cls.getName();
    }

    private Map<String, Integer> getNumberOfClassNameOccurrencesInQueue() throws NoSuchFieldException, SecurityException {
        HashMap map = new HashMap();
        for (Runnable runnable : (Runnable[]) getQueue().toArray(new Runnable[0])) {
            String className = getClassName(runnable);
            map.put(className, Integer.valueOf((map.containsKey(className) ? ((Integer) map.get(className)).intValue() : 0) + 1));
        }
        return map;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (RejectedExecutionException e16) {
            throw new RejectedExecutionException("Prominent classes in AsyncTask: " + findClassNamesWithTooManyRunnables(getNumberOfClassNameOccurrencesInQueue()), e16);
        }
    }

    public ChromeThreadPoolExecutor(int i16, int i17, long j16, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i16, i17, j16, timeUnit, blockingQueue, threadFactory);
        allowCoreThreadTimeOut(true);
    }
}
