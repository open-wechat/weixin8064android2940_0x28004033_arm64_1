package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;

/* loaded from: classes7.dex */
public class l0 implements com.tencent.mm.pluginsdk.ui.chat.p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceChattingUI.AppBrandServiceChattingFmUI f189686a;

    public l0(AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI) {
        this.f189686a = appBrandServiceChattingFmUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.p4
    public boolean a(boolean z16) throws Resources.NotFoundException {
        AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI = this.f189686a;
        h21.r4 r4Var = appBrandServiceChattingFmUI.f186519x0;
        if (r4Var != null) {
            h21.q4 q4Var = (h21.q4) r4Var.f258366a.get(0);
            if (appBrandServiceChattingFmUI.M == 2 && appBrandServiceChattingFmUI.N.f73059g.equals(q4Var.f258341a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "[bizmenu]onBackFromContact username:%s path:%s", q4Var.f258341a, q4Var.f258342b);
                AppBrandServiceChattingUI.AppBrandServiceChattingFmUI.Q0(appBrandServiceChattingFmUI, q4Var.f258342b);
                return true;
            }
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = 1080;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ba(appBrandServiceChattingFmUI.getContext(), q4Var.f258341a, "", 0, q4Var.f258343c, q4Var.f258342b, appBrandStatObject, appBrandServiceChattingFmUI.S0());
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "[mOnOpenMiniProgramBtnClickListener]wxaBizMenu or wxaBizMenu.ButtonList is empty, error", null);
        }
        return true;
    }
}
