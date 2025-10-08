package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m3 f175622d = new m3();

    public m3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.webview.core.p1 p1Var = com.tencent.mm.plugin.webview.core.r1.f171936a;
        boolean z16 = false;
        if (vj.ma.a() && ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) q3.f176611e).getValue()).i("ImmersiveStyleFromUrl", false)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
