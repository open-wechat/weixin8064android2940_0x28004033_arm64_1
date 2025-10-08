package nt0;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f314559d = new z0();

    public z0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_teen_mode_h5_no_access_url, "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/readtemplate?t=teenmodeban/index", true);
        if (strFa == null) {
            return "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/readtemplate?t=teenmodeban/index";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeService", "webViewTeenModeNoAccessUrl: ".concat(strFa), null);
        return strFa;
    }
}
