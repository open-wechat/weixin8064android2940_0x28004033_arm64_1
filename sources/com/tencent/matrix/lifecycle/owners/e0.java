package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f34129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34130e;

    public e0(y yVar, String str) {
        this.f34129d = yVar;
        this.f34130e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = f0.f34132a;
        ((com.tencent.matrix.lifecycle.supervisor.w) this.f34129d).a(this.f34130e, f0.f34148q);
    }
}
