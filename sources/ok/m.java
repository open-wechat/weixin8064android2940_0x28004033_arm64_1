package ok;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: e, reason: collision with root package name */
    public static m f320318e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f320319a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f320320b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f320321c;

    /* renamed from: d, reason: collision with root package name */
    public int f320322d;

    public m() {
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(33);
        this.f320321c = new LinkedList();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        Object[] objArr = {Integer.valueOf(iAvailableProcessors)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioThreadPool", "getNormalCorePoolSize cpuCount:%d", objArr);
        int i17 = (iAvailableProcessors * 2) + 2;
        if (i17 > 32) {
            i17 = 32;
        } else if (i17 < 8) {
            i17 = 8;
        }
        this.f320322d = i17;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i17, 32, 120L, TimeUnit.SECONDS, priorityBlockingQueue, new l());
        this.f320320b = threadPoolExecutor;
        threadPoolExecutor.setMaximumPoolSize(32);
        m2.j("MicroMsg.Mix.AudioThreadPool", "new AudioThreadPool poolSize:%d", Integer.valueOf(i17));
    }

    public static m a() {
        if (f320318e == null) {
            synchronized (m.class) {
                if (f320318e == null) {
                    f320318e = new m();
                }
            }
        }
        return f320318e;
    }

    public static void b(n nVar) {
        m mVarA = a();
        synchronized (mVarA.f320319a) {
            nVar.h();
            mVarA.f320321c.add(nVar);
            int i16 = mVarA.f320322d;
            if (mVarA.f320321c.size() > i16) {
                mVarA.d(i16 + 2);
            }
        }
        mVarA.f320320b.execute(nVar);
    }

    public static void c(n nVar) {
        m mVarA = a();
        synchronized (mVarA.f320319a) {
            mVarA.f320321c.remove(nVar);
            if (mVarA.f320321c.size() <= 4) {
                mVarA.f320322d = 4;
                mVarA.d(4);
            }
        }
        mVarA.f320320b.remove(nVar);
    }

    public void d(int i16) {
        if (i16 > 32) {
            this.f320322d = 32;
        } else if (i16 < 4) {
            this.f320322d = 4;
        } else {
            this.f320322d = i16;
        }
        Object[] objArr = {Integer.valueOf(i16)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioThreadPool", "setCorePoolSize poolSize:%d", objArr);
        this.f320320b.setCorePoolSize(i16);
    }
}
