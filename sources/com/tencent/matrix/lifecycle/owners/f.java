package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f34131d;

    public f(i iVar) {
        this.f34131d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            i.a(this.f34131d);
        } catch (Throwable th6) {
            vi.j.d("Matrix.lifecycle.FgService", th6, "", new Object[0]);
        }
    }
}
