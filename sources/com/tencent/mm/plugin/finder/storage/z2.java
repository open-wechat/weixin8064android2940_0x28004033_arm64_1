package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z2 f120733d = new z2();

    public z2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.1f, "\u70b9\u8d5e\u540e\u7981\u6b62\u6ed1\u52a8\u95f4\u9694(\u79d2)");
        dVar.c(iw1.c0.clicfg_finder_after_like_forbid_scroll_time, false);
        dVar.a("FINDER_AFTER_LIKE_FORBID_SCROLL_TIME", ph5.c0.i(Float.valueOf(10.0f), Float.valueOf(5.0f), Float.valueOf(0.1f)), ph5.c0.i("10\u79d2(\u6d4b\u8bd5\u7528)", "5\u79d2(\u6d4b\u8bd5\u7528)", "0.1\u79d2(\u9ed8\u8ba4)"));
        return dVar;
    }
}
