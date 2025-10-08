package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final u f152052d = new u();

    public u() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean z17 = false;
        if (com.tencent.mm.sdk.platformtools.r4.H("ColorfulQRConfig").getBoolean("focusDisable", false)) {
            z16 = false;
        } else {
            z16 = !(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_colorful_qrcode_disable_locally_generated, 0) == 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ColorfulQRConfig", "canUseQRCodeLocallyGenerated: " + z16, null);
        }
        if (z16 && com.tencent.mm.sdk.platformtools.r4.H("LocalGenFinishSuccess").getBoolean("LocalGenFinishSuccess", true)) {
            z17 = true;
        }
        return Boolean.valueOf(z17);
    }
}
