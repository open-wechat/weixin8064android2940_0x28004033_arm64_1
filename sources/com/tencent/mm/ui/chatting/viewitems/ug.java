package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes7.dex */
public class ug extends com.tencent.mm.ui.chatting.q5 {

    /* renamed from: g, reason: collision with root package name */
    public final a0 f192797g;

    public ug(nx4.c cVar, a0 a0Var) {
        super(cVar);
        this.f192797g = a0Var;
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int i16;
        String str;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeishiVideoClickListener", "weishi chatItemClick, content is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347434h2) && com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347430g2)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVarU.f347439j, cVar.B() ? "groupmessage" : "singlemessage"));
            intent.putExtra("webpageTitle", qVarU.f347423f);
            intent.putExtra("shortUrl", qVarU.f347439j);
            oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        String strV = cVar.v();
        String strW = this.f192797g.w(cVar, i8Var);
        Bundle bundle = new Bundle();
        if (cVar.B()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(i8Var.P0()));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strW);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str2 = qVarU.f347415d;
        int i17 = qVarU.F;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str2, i17);
        bundle.putString("stat_weishi_app_name", (mVarH == null || (str = mVarH.field_appName) == null || str.trim().length() <= 0) ? qVarU.G : mVarH.field_appName);
        bundle.putString("stat_weishi_app_id", qVarU.f347415d);
        bundle.putString("stat_weishi_source_username", qVarU.f347487v);
        rn0.a aVar = (rn0.a) qVarU.x(rn0.a.class);
        bundle.putBoolean("stat_weishi_from_opensdk", aVar != null && aVar.D == 1);
        bundle.putString("stat_weishi_msg_img_path", i8Var.I0());
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        bundle.putString("stat_weishi_thumb_path", com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), true));
        bundle.putString("stat_weishi_thumb_url", aVar != null ? aVar.C : null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(16979, qVarU.f347434h2, qVarU.f347426f2, 0, 1);
        g0Var.idkeyStat(1129L, 0L, 1L, false);
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        Activity activityG = cVar.g();
        boolean zB = cVar.B();
        ((com.tencent.mm.plugin.appbrand.launching.oc) b5Var).getClass();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        LaunchParamsOptional launchParamsOptional = new LaunchParamsOptional();
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        if (bundle.getBoolean("stat_weishi_from_opensdk", false)) {
            rn0.a aVar2 = (rn0.a) qVarU.x(rn0.a.class);
            if (aVar2 == null || (i16 = aVar2.M) <= 0) {
                appBrandStatObject.f82713f = 1036;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchWeishiVideoMiniProgram use VISIT_SCENE_FROM_OPEN_SDK scene", null);
            } else {
                appBrandStatObject.f82713f = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchWeishiVideoMiniProgram use launchscene:%d", Integer.valueOf(i16));
            }
            StringBuilder sb6 = new StringBuilder();
            String str3 = qVarU.f347415d;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(":");
            String strA = eo.r0.a(qVarU.f347439j);
            if (strA == null) {
                strA = "";
            }
            sb6.append(strA);
            sb6.append(":");
            String str4 = qVarU.f347446k2;
            sb6.append(str4 != null ? str4 : "");
            appBrandStatObject.f82714g = sb6.toString();
            appBrandStatObject.f82711d = zB ? 2 : 1;
            if (zB) {
                strW = String.format("%s:%s", strV, strW);
            }
            appBrandStatObject.f82712e = strW;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchWeishiVideoMiniProgram, from opensdk appmsg, scene:%s", Integer.valueOf(appBrandStatObject.f82713f));
            if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347450l2)) {
                appBrandStatObject.f82714g += ":0";
            } else {
                appBrandStatObject.f82714g += ":1";
            }
            appBrandLaunchReferrer.f72895e = qVarU.f347415d;
            appBrandLaunchReferrer.f72894d = 4;
        } else {
            String str5 = qVarU.f347446k2;
            if (zB) {
                appBrandStatObject.f82713f = 1008;
                appBrandStatObject.f82714g = strV + ":" + strW + ":" + str5;
            } else {
                appBrandStatObject.f82713f = 1007;
                appBrandStatObject.f82714g = strW + ":" + str5;
            }
            appBrandStatObject.f82711d = com.tencent.mm.plugin.appbrand.report.w0.a(appBrandStatObject.f82713f, bundle);
            appBrandStatObject.f82712e = com.tencent.mm.plugin.appbrand.report.w0.b(appBrandStatObject.f82713f, bundle);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchWeishiVideoMiniProgram, from chatting appmsg, scene:%s", Integer.valueOf(appBrandStatObject.f82713f));
            appBrandLaunchReferrer.f72895e = qVarU.f347415d;
            appBrandLaunchReferrer.f72894d = 6;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347450l2)) {
            launchParamsOptional.f66309d = strV;
            launchParamsOptional.f66310e = qVarU.f347450l2;
        }
        c71.b2.a(qVarU.f347434h2);
        AppBrandLaunchProxyUI.V6(activityG, qVarU.f347430g2, qVarU.f347434h2, qVarU.f347426f2, qVarU.f347494w2, qVarU.f347498x2, appBrandStatObject, appBrandLaunchReferrer, launchParamsOptional);
    }
}
