package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f120066d = new n1();

    public n1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oh5.l lVarFa = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).fa();
        r32.a aVar = new r32.a(0, "\u8bbe\u5907\u5206\u6570", null);
        aVar.a("DEVICE_SCORE", ph5.c0.i(0, 1), ph5.c0.i("CPU\u5206\u6570:" + ((Number) lVarFa.f319907d).floatValue(), "GPU\u5206\u6570:" + ((Number) lVarFa.f319908e).floatValue()));
        return aVar;
    }
}
