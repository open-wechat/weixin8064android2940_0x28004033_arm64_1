package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes8.dex */
public class u4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h21.b5 f80355d;

    /* renamed from: e */
    public final /* synthetic */ v4 f80356e;

    public u4(v4 v4Var, h21.b5 b5Var) {
        this.f80356e = v4Var;
        this.f80355d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxaPkgWrappingInfo wxaPkgWrappingInfoCall;
        v4 v4Var = this.f80356e;
        h21.b5 b5Var = this.f80355d;
        try {
            String str = b5Var.field_appId;
            x4 x4Var = v4Var.f80389d;
            String str2 = x4Var.f80491e;
            String str3 = x4Var.f80492f;
            int i16 = x4Var.f80490d;
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0 = b5Var.F0();
            x4 x4Var2 = v4Var.f80389d;
            hb hbVar = new hb(str, 0, str2, str3, i16, wxaAttributes$WxaVersionInfoF0, x4Var2.f80489c, x4Var2.f80497k, x4Var2.f80495i, x4Var2.f80496j, true, x4Var2.f80498l);
            hbVar.g(false);
            wxaPkgWrappingInfoCall = hbVar.call();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "%s, prepare pkg exp = %s", b5Var.field_appId, e16);
            wxaPkgWrappingInfoCall = null;
        }
        ((n7) v4Var.f80389d.f80494h).b(wxaPkgWrappingInfoCall == null ? b71.j.UPDATE_FAILED : b71.j.UPDATE_READY, b5Var.F0().f73023d, b5Var.F0().f73024e, null, null, wxaPkgWrappingInfoCall);
        if (wxaPkgWrappingInfoCall != null) {
            try {
                h21.b5 b5VarG1 = com.tencent.mm.plugin.appbrand.app.h9.Pa().G1(v4Var.f80389d.f80487a, new String[0]);
                if (b5VarG1.F0().f73023d == b5Var.F0().f73023d) {
                    ((h21.g3) com.tencent.mm.plugin.appbrand.app.h9.Ma(h21.g3.class)).X1(b5VarG1);
                }
            } catch (Exception unused) {
                x4 x4Var3 = v4Var.f80389d;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "appUsername(%s) appId(%s) update backup attr get exception", x4Var3.f80487a, x4Var3.f80488b);
            }
        }
    }
}
