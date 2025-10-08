package com.tencent.mm.rfx.inner;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final i f181764d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f181765e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f181766f = false;

    public h(i iVar) {
        this.f181764d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((c) this.f181764d).run();
            synchronized (this) {
                this.f181765e = true;
                notifyAll();
                ((c) this.f181764d).b(this.f181766f);
            }
        } catch (Throwable th6) {
            synchronized (this) {
                this.f181765e = true;
                notifyAll();
                ((c) this.f181764d).b(this.f181766f);
                throw th6;
            }
        }
    }
}
