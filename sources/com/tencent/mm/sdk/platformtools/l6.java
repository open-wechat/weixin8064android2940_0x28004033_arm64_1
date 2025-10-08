package com.tencent.mm.sdk.platformtools;

import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class l6 extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public int f182319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f182320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(m6 m6Var, j6 j6Var) {
        super(m6Var.f182344e);
        this.f182320e = m6Var;
        this.f182319d = 60;
        setPriority(m6Var.f182343d);
        m6Var.f182346g.add(this);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        k6 k6Var;
        while (this.f182319d > 0) {
            synchronized (this.f182320e.f182345f) {
                try {
                    m6 m6Var = this.f182320e;
                    if (m6Var.f182341b) {
                        m6Var.f182345f.wait();
                    }
                } catch (Exception e16) {
                    m2.n("QueueWorkerThread.QueueWorkerThread", e16, "", new Object[0]);
                }
            }
            try {
                k6Var = (k6) this.f182320e.f182340a.poll(2000L, TimeUnit.MILLISECONDS);
            } catch (Exception e17) {
                m2.n("QueueWorkerThread.QueueWorkerThread", e17, "", new Object[0]);
                k6Var = null;
            }
            if (k6Var == null) {
                this.f182319d--;
            } else {
                this.f182319d = 60;
                if (k6Var.a()) {
                    q3 q3Var = this.f182320e.f182347h;
                    q3Var.sendMessage(q3Var.obtainMessage(0, k6Var));
                }
            }
        }
        this.f182320e.f182346g.remove(this);
        this.f182320e.f182340a.size();
        this.f182320e.f182346g.size();
    }
}
