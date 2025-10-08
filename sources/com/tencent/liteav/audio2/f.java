package com.tencent.liteav.audio2;

/* loaded from: classes11.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final e f27796a;

    private f(e eVar) {
        this.f27796a = eVar;
    }

    public static Runnable a(e eVar) {
        return new f(eVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a(this.f27796a);
    }
}
