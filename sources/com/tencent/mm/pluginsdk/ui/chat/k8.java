package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.autogen.events.ReportMsgClickEvent;
import com.tencent.mm.autogen.events.StartWebViewEvent;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.launching.oc;
import dl.dr;
import dl.je;
import dl.qx;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k8 implements View.OnClickListener {

    /* renamed from: d */
    public final Context f180077d;

    public k8(Context context) {
        this.f180077d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/SourceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        boolean z16 = tag instanceof q8;
        boolean z17 = false;
        Context context = this.f180077d;
        if (z16) {
            q8 q8Var = (q8) tag;
            if (q8Var != null) {
                if ("wx7fa037cc7dfabad5".equals(q8Var.f180192a)) {
                    m14.g.a(33);
                    if (((com.tencent.mm.storage.o3) nt0.n8.b().r()).n("gh_43f2581f6fd6", true).u2()) {
                        Intent intent = new Intent();
                        intent.putExtra("Chat_User", "gh_43f2581f6fd6");
                        intent.putExtra("finish_direct", true);
                        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
                    } else {
                        Intent intent2 = new Intent();
                        intent2.putExtra("Contact_User", "gh_43f2581f6fd6");
                        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                    }
                } else if ("wx485a97c844086dc9".equals(q8Var.f180192a)) {
                    if (((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).fa()) {
                        Intent intent3 = new Intent();
                        intent3.putExtra("shake_music", true);
                        intent3.putExtra("enter_from_scene", 3);
                        ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(context, intent3, false);
                    }
                } else if ("wxfbc915ff7c30e335".equals(q8Var.f180192a)) {
                    if (!cv0.c.h()) {
                        Intent intent4 = new Intent();
                        intent4.putExtra("BaseScanUI_select_scan_mode", 1);
                        if (!gp.b.g(context) && !gp.b.x(context) && !gp.b.c(context, true)) {
                            oq4.l.j(context, "scanner", ".ui.BaseScanUI", intent4, null);
                        }
                    }
                } else if ("wxaf060266bfa9a35c".equals(q8Var.f180192a) && ((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).fa()) {
                    Intent intent5 = new Intent();
                    intent5.putExtra("shake_tv", true);
                    intent5.putExtra("enter_from_scene", 3);
                    ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(context, intent5, false);
                }
                z17 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SourceClickListener", "localAppRedirectHandle: but info or v is null", null);
            }
            if (!z17) {
                String strB = com.tencent.mm.pluginsdk.model.app.k1.b(context, q8Var.f180192a, q8Var.f180193b);
                StartWebViewEvent startWebViewEvent = new StartWebViewEvent();
                qx qxVar = startWebViewEvent.f52202g;
                qxVar.f213958a = strB;
                qxVar.f213959b = context;
                startWebViewEvent.e();
            }
        } else if (tag instanceof p8) {
            p8 p8Var = (p8) tag;
            GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
            je jeVar = gameCenterOperationEvent.f51702g;
            jeVar.f213270a = 2;
            jeVar.f213275f = p8Var.f180174e;
            jeVar.f213276g = "chatting_src=" + p8Var.f180174e;
            jeVar.f213272c = p8Var.f180170a;
            jeVar.f213271b = context;
            gameCenterOperationEvent.e();
            ReportMsgClickEvent reportMsgClickEvent = new ReportMsgClickEvent();
            dr drVar = reportMsgClickEvent.f52034g;
            drVar.f212637a = context;
            drVar.f212643g = p8Var.f180174e;
            drVar.f212638b = p8Var.f180170a;
            drVar.f212639c = p8Var.f180171b;
            drVar.f212641e = p8Var.f180173d;
            drVar.f212640d = p8Var.f180172c;
            drVar.f212644h = 5;
            drVar.f212642f = p8Var.f180175f;
            drVar.f212645i = p8Var.f180176g;
            drVar.f212646j = "";
            drVar.f212647k = p8Var.f180177h;
            reportMsgClickEvent.e();
        } else if (tag instanceof n8) {
            n8 n8Var = (n8) tag;
            String str = n8Var.f180145a;
            yt.d dVarA = yt.d.a(str);
            final int intExtra = n8Var.f180146b ? e81.f.CTRL_INDEX : e81.j.CTRL_INDEX;
            if (context instanceof Activity) {
                intExtra = ((Activity) context).getIntent().getIntExtra("KOpenArticleSceneFromScene", intExtra);
            }
            wy4.f.i0(3, n8Var.f180146b, str);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            final int i16 = dVarA.f439252d;
            String strA = rn0.f0.a(str, i16, intExtra, iCurrentTimeMillis);
            final Intent intent6 = new Intent();
            intent6.putExtra("geta8key_scene", 101);
            intent6.putExtra("msgUsername", (String) null);
            intent6.putExtra("geta8key_username", (String) null);
            com.tencent.mm.modelimage.y0.b(context, strA, intent6, new di5.q() { // from class: com.tencent.mm.pluginsdk.ui.chat.k8$$a
                /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
                @Override // di5.q
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
                    /*
                        r8 = this;
                        int r5 = r1
                        int r6 = r2
                        android.content.Intent r7 = r3
                        r1 = r9
                        android.content.Context r1 = (android.content.Context) r1
                        r2 = r10
                        java.lang.String r2 = (java.lang.String) r2
                        java.lang.Integer r11 = (java.lang.Integer) r11
                        java.lang.Class<sj1.u> r9 = sj1.u.class
                        wg0.a r10 = rg0.j1.s(r9)
                        sj1.u r10 = (sj1.u) r10
                        rj1.f0 r10 = (rj1.f0) r10
                        r10.getClass()
                        boolean r10 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(r5)
                        if (r10 == 0) goto L37
                        wg0.a r9 = rg0.j1.s(r9)
                        sj1.u r9 = (sj1.u) r9
                        int r3 = r11.intValue()
                        r4 = 1
                        r0 = r9
                        rj1.f0 r0 = (rj1.f0) r0
                        boolean r9 = r0.M(r1, r2, r3, r4, r5, r6, r7)
                        if (r9 == 0) goto L37
                        r9 = 1
                        goto L38
                    L37:
                        r9 = 0
                    L38:
                        java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.k8$$a.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        } else if (tag instanceof o8) {
            o8 o8Var = (o8) tag;
            WxaInfo wxaInfo = o8Var.f180160a;
            j11.w0 w0Var = new j11.w0();
            w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX;
            w0Var.f275952b = wxaInfo.f67120d;
            String str2 = wxaInfo.f67123g;
            w0Var.f275960f = str2;
            w0Var.f275968l = wxaInfo.f67124h;
            w0Var.f275954c = wxaInfo.f67126m;
            String str3 = o8Var.f180161b;
            String str4 = o8Var.f180162c;
            if (pz4.x0.a(str3, str4)) {
                w0Var.f275953b0 = new AppBrandLaunchModeParams("subpackage");
                w0Var.f275951a0 = str4;
            }
            w0Var.f275977u = str3;
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
            ((com.tencent.mm.plugin.appbrand.report.h0) ((com.tencent.mm.plugin.appbrand.service.g4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.g4.class))).aa(wxaInfo.b(), rg0.j1.b().h(), vt0.d.a(str3), str3, ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str3), "", System.currentTimeMillis(), 1, wxaInfo.f67120d, str2 == null ? "" : str2, wxaInfo.a());
        } else if (tag instanceof m8) {
            try {
                String str5 = ((m8) tag).f180111a.f67117d;
                int i17 = ((m8) tag).f180111a.f67118e;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/SourceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                if (i17 == 10 || i17 == 12) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    b32.a1.f11528a.n(context, ((m8) tag).f180111a.f67117d, false);
                    ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/SourceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).ga(3, str5);
                if (str5.startsWith("liteapp://")) {
                    Uri uri = Uri.parse(str5);
                    String host = uri.getHost();
                    String queryParameter = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                    String queryParameter2 = uri.getQueryParameter("query");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceClickListener", "url: " + str5 + ", host: " + uri.getHost() + ", path: " + queryParameter + ", query: " + queryParameter2, null);
                    i40.d0 d0Var = new i40.d0();
                    d0Var.f266620a = host;
                    d0Var.f266621b = queryParameter;
                    d0Var.f266622c = queryParameter2;
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new l8(this, d0Var));
                } else {
                    Intent intent7 = new Intent();
                    intent7.putExtra("rawUrl", str5);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent7, null);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceClickListener", "SourceImgSourceInfoTag handle Exception, " + e16.getMessage(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/SourceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
