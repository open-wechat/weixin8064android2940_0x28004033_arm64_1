package com.tencent.tav.decoder;

import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes11.dex */
public abstract class ReActionThread extends Thread {
    private static final String TAG = "ReActionThread";
    private boolean hasAction;
    private boolean release;

    public ReActionThread(String str) {
        super(str);
        this.release = false;
        this.hasAction = false;
    }

    public void action() {
        this.hasAction = true;
        synchronized (this) {
            notifyAll();
        }
        Logger.v(TAG, "action: " + this + " " + hashCode());
    }

    public abstract void doAction();

    public synchronized void release() {
        if (!this.release) {
            this.release = true;
            synchronized (this) {
                notifyAll();
                try {
                    synchronized (this) {
                        wait(20L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Logger.d(TAG, "run start: " + this + " " + hashCode());
        while (!this.release) {
            while (!this.hasAction && !this.release) {
                synchronized (this) {
                    try {
                        wait(10L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            this.hasAction = false;
            if (!this.release) {
                doAction();
            }
            synchronized (this) {
                notifyAll();
            }
        }
        Logger.d(TAG, "run finish: " + this + " " + hashCode());
    }
}
