package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;

/* loaded from: classes6.dex */
public final class re {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f81976b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f81977a;

    public re(Context context, h7 pageView, com.tencent.mm.ui.widget.dialog.i1 actionSheet, f3 actionSheetController) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(actionSheet, "actionSheet");
        kotlin.jvm.internal.o.g(actionSheetController, "actionSheetController");
        String str = "MicroMsg.AppBrand.SupportRecentForwardController#" + hashCode();
        this.f81977a = str;
        com.tencent.mm.plugin.appbrand.k6 k6VarT1 = pageView.T1();
        if (k6VarT1 != null && 1158 == k6VarT1.D1()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "trySupportIfNeed, not need 1", null);
            return;
        }
        if (!(com.tencent.mm.plugin.appbrand.menu.u0.SHOW_CLICKABLE == com.tencent.mm.plugin.appbrand.menu.k0.d(context, pageView))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "trySupportIfNeed, not need 2", null);
            return;
        }
        if (actionSheet.I1 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "trySupportIfNeed, not need 3", null);
            return;
        }
        com.tencent.mm.pluginsdk.forward.m mVar = ((qo4.w1) bv4.n0.c(qo4.w1.class)) != null ? new com.tencent.mm.pluginsdk.forward.m() : null;
        if (mVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "trySupportIfNeed, recentForwardMenuHelper is null", null);
            return;
        }
        ke keVar = new ke(context, pageView, actionSheetController);
        actionSheet.f198464n = new ne(mVar, context, actionSheet, actionSheetController);
        actionSheet.f198477u = new pe(mVar, this, context, pageView, keVar);
        actionSheet.f198479v = new qe(mVar, actionSheet);
    }
}
