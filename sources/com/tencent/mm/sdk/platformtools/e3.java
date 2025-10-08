package com.tencent.mm.sdk.platformtools;

/* loaded from: classes13.dex */
public class e3 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f182042a;

    public e3() {
        this.f182042a = false;
    }

    public boolean a(long j16) {
        boolean z16;
        if (j16 == 0) {
            synchronized (this) {
                while (!this.f182042a) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            return true;
        }
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j17 = j16 + jCurrentTimeMillis;
            while (!this.f182042a && jCurrentTimeMillis < j17) {
                try {
                    wait(j17 - jCurrentTimeMillis);
                } catch (InterruptedException unused2) {
                }
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            z16 = this.f182042a;
        }
        return z16;
    }

    public void b() {
        synchronized (this) {
            this.f182042a = false;
        }
    }

    public void c() {
        synchronized (this) {
            boolean z16 = this.f182042a;
            this.f182042a = true;
            if (!z16) {
                notifyAll();
            }
        }
    }

    public String toString() {
        return "MMConditionVariable[" + hashCode() + "," + this.f182042a + "]";
    }

    public e3(boolean z16) {
        this.f182042a = z16;
    }
}
