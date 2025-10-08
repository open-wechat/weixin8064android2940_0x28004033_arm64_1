package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;

/* loaded from: classes7.dex */
public class m0 implements com.tencent.mm.pluginsdk.ui.span.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceChattingUI.AppBrandServiceChattingFmUI f189716a;

    public m0(AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI) {
        this.f189716a = appBrandServiceChattingFmUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object a(xp4.l3 l3Var) {
        int i16 = l3Var.f426039d;
        if (i16 == 1 || i16 == 25 || i16 == 30 || i16 == 31) {
            return this.f189716a.f186525f.v();
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object b(xp4.l3 l3Var) throws Resources.NotFoundException {
        String str;
        if (l3Var.f426039d != 45) {
            return null;
        }
        String str2 = new String(Base64.decode(l3Var.e(), 0));
        try {
            String strOptString = new lf0.g((String) l3Var.b(String.class)).optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strOptString == null) {
                strOptString = "";
            }
            str = new String(Base64.decode(strOptString, 0));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "json parse fail: e = %s", e16);
            str = "";
        }
        AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI = this.f189716a;
        if (appBrandServiceChattingFmUI.M == 2 && appBrandServiceChattingFmUI.N.f73056d.equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "onBackFromContact appId:%s path:%s", str2, str);
            AppBrandServiceChattingUI.AppBrandServiceChattingFmUI.Q0(appBrandServiceChattingFmUI, str);
            return Boolean.TRUE;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1081;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(appBrandServiceChattingFmUI.getContext(), null, str2, 0, 0, str, appBrandStatObject);
        return null;
    }
}
