package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x4 f120635d = new x4();

    public x4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(1.0f, "\u89c6\u9891\u53f7\u5f39\u5e55\u6ed1\u52a8\u65f6\u957f\u500d\u6570");
        o32.g.d(dVar, iw1.d0.clicfg_finder_bullet_duration_scale, false, 2, null);
        dVar.a("FINDER_BULLET_DURATION_SCALE", ph5.c0.i(Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(1.2f), Float.valueOf(1.5f), Float.valueOf(2.0f)), ph5.c0.i("\u9ed8\u8ba4", "0.5\u500d", "1.2\u500d", "1.5\u500d", "2.0\u500d"));
        return dVar;
    }
}
