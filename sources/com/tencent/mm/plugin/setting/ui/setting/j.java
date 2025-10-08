package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final j f151685d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_profile_qrcode_url_with_style_disable, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "enableQrCodeUrlWithStyle " + iSa, null);
        return Boolean.valueOf(iSa == 1);
    }
}
