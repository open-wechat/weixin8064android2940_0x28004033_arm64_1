package com.tencent.tmassistantsdk.downloadservice;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.util.TMLog;
import ie0.a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;

/* loaded from: classes11.dex */
public class DownloadThreadPool {
    public static final String TAG = "DownloadThreadPool";
    protected static DownloadThreadPool mDownloadThreadPool;
    final ArrayList<TaskThread> mDownloadThreadList;
    final ArrayList<DownloadTask> mExecList;
    protected final Comparator<DownloadTask> mPriorityQueueComparator;
    final Object mTaskLock;
    final Object mThreadlock;
    final PriorityQueue<DownloadTask> mWaitingList;

    public class TaskThread extends Thread {
        private byte _hellAccFlag_;
        private int mIndex;

        public TaskThread(int i16) {
            this.mIndex = i16;
            setName("download_thread_" + this.mIndex);
            start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            DownloadTask downloadTaskRemove;
            TMLog.i(DownloadThreadPool.TAG, "Thread " + this.mIndex + " starts running...");
            while (true) {
                synchronized (DownloadThreadPool.this.mThreadlock) {
                    try {
                        TMLog.i(DownloadThreadPool.TAG, "Thread " + this.mIndex + " is waitting...");
                        DownloadThreadPool.this.mThreadlock.wait();
                    } catch (InterruptedException e16) {
                        TMLog.i(DownloadThreadPool.TAG, "Thread " + this.mIndex + " is interrupted...");
                        m2.n(DownloadThreadPool.TAG, e16, "", new Object[0]);
                        return;
                    }
                }
                if (Thread.currentThread().isInterrupted()) {
                    TMLog.i(DownloadThreadPool.TAG, "Thread " + this.mIndex + " is interrupted...");
                    return;
                }
                while (DownloadThreadPool.this.hasWaitingTask()) {
                    synchronized (DownloadThreadPool.this.mTaskLock) {
                        if (DownloadThreadPool.this.mWaitingList.size() > 0) {
                            downloadTaskRemove = DownloadThreadPool.this.mWaitingList.remove();
                            DownloadThreadPool.this.mExecList.add(downloadTaskRemove);
                        } else {
                            downloadTaskRemove = null;
                        }
                    }
                    if (Thread.currentThread().isInterrupted()) {
                        TMLog.i(DownloadThreadPool.TAG, "Thread " + this.mIndex + " is interrupted...");
                        return;
                    }
                    if (downloadTaskRemove != null) {
                        TMLog.i(DownloadThreadPool.TAG, "TaskThread::Run ThreadName: " + getName() + " url: " + downloadTaskRemove.getDownloadURI());
                        PowerManager.WakeLock wakeLock = DownloadHelper.getWakeLock();
                        downloadTaskRemove.exec(getName());
                        if (wakeLock != null) {
                            a.c(wakeLock, "com/tencent/tmassistantsdk/downloadservice/DownloadThreadPool$TaskThread", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                            wakeLock.release();
                            a.f(wakeLock, "com/tencent/tmassistantsdk/downloadservice/DownloadThreadPool$TaskThread", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                        }
                    }
                    synchronized (DownloadThreadPool.this.mTaskLock) {
                        if (downloadTaskRemove != null) {
                            DownloadThreadPool.this.mExecList.remove(downloadTaskRemove);
                        }
                    }
                }
            }
        }
    }

    private DownloadThreadPool() {
        Comparator<DownloadTask> comparator = new Comparator<DownloadTask>() { // from class: com.tencent.tmassistantsdk.downloadservice.DownloadThreadPool.1
            @Override // java.util.Comparator
            public int compare(DownloadTask downloadTask, DownloadTask downloadTask2) {
                if (downloadTask.getPriority() > downloadTask2.getPriority()) {
                    return 1;
                }
                return downloadTask.getPriority() == downloadTask2.getPriority() ? 0 : -1;
            }
        };
        this.mPriorityQueueComparator = comparator;
        this.mWaitingList = new PriorityQueue<>(16, comparator);
        this.mExecList = new ArrayList<>();
        this.mDownloadThreadList = new ArrayList<>();
        this.mThreadlock = new Object();
        this.mTaskLock = new Object();
        int maxTaskNum = DownloadSetting.getInstance().getMaxTaskNum();
        for (int i16 = 0; i16 < maxTaskNum; i16++) {
            this.mDownloadThreadList.add(new TaskThread(i16));
        }
    }

    public static DownloadThreadPool getInstance() {
        if (mDownloadThreadPool == null) {
            mDownloadThreadPool = new DownloadThreadPool();
        }
        return mDownloadThreadPool;
    }

    public int addDownloadTask(DownloadTask downloadTask) {
        int taskId;
        synchronized (this.mTaskLock) {
            this.mWaitingList.add(downloadTask);
            synchronized (this.mThreadlock) {
                this.mThreadlock.notifyAll();
            }
            taskId = downloadTask.getTaskId();
        }
        return taskId;
    }

    public void cancelDownloadTask(final int i16) {
        new Thread(new Runnable() { // from class: com.tencent.tmassistantsdk.downloadservice.DownloadThreadPool.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (DownloadThreadPool.this.mTaskLock) {
                    Iterator<DownloadTask> it = DownloadThreadPool.this.mExecList.iterator();
                    while (it.hasNext()) {
                        DownloadTask next = it.next();
                        if (next.getTaskId() == i16) {
                            next.cancel();
                            DownloadThreadPool.this.mExecList.remove(next);
                            return;
                        }
                    }
                    Iterator<DownloadTask> it5 = DownloadThreadPool.this.mWaitingList.iterator();
                    while (it5.hasNext()) {
                        DownloadTask next2 = it5.next();
                        if (next2.getTaskId() == i16) {
                            next2.cancel();
                            DownloadThreadPool.this.mWaitingList.remove(next2);
                            return;
                        }
                    }
                }
            }
        }).start();
    }

    public DownloadTask getDownloadTask(String str) {
        synchronized (this.mTaskLock) {
            Iterator<DownloadTask> it = this.mExecList.iterator();
            while (it.hasNext()) {
                DownloadTask next = it.next();
                if (next.getDownloadURI().equals(str)) {
                    return next;
                }
            }
            Iterator<DownloadTask> it5 = this.mWaitingList.iterator();
            while (it5.hasNext()) {
                DownloadTask next2 = it5.next();
                if (next2.getDownloadURI().equals(str)) {
                    return next2;
                }
            }
            return null;
        }
    }

    public boolean hasWaitingTask() {
        boolean z16;
        synchronized (this.mTaskLock) {
            z16 = this.mWaitingList.size() > 0;
        }
        return z16;
    }
}
