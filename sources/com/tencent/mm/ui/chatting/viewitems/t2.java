package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GiftCardEvent;
import com.tencent.mm.repairer.config.chatting.asyncbind.RepairerConfigChatListAsyncBind_AppMsg;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import wq4.ux6;

/* loaded from: classes7.dex */
public class t2 extends a0 implements com.tencent.mm.ui.chatting.a6, tz4.a {

    /* renamed from: s */
    public nx4.c f192456s;

    /* renamed from: t */
    public com.tencent.mm.ui.chatting.v5 f192457t;

    /* renamed from: u */
    public com.tencent.mm.ui.chatting.y5 f192458u;

    /* renamed from: v */
    public com.tencent.mm.ui.chatting.w5 f192459v;

    /* renamed from: w */
    public com.tencent.mm.ui.chatting.z5 f192460w;

    /* JADX WARN: Removed duplicated region for block: B:107:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Z(rn0.q r16, nx4.c r17, com.tencent.mm.storage.i8 r18, com.tencent.mm.ui.chatting.viewitems.ss r19) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.t2.Z(rn0.q, nx4.c, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.viewitems.ss):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a0(rn0.q r19, nx4.c r20, com.tencent.mm.storage.i8 r21, com.tencent.mm.ui.chatting.viewitems.ss r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.t2.a0(rn0.q, nx4.c, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.viewitems.ss):boolean");
    }

    public static boolean b0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        String str = qVar.f347439j;
        int i16 = 0;
        if (str == null || str.equals("")) {
            return false;
        }
        if (pw3.m0.d(qVar.f347506z2)) {
            Intent intent = new Intent();
            intent.putExtra("sns_landig_pages_from_source", 5);
            intent.putExtra("msg_id", i8Var.getMsgId());
            intent.putExtra("msg_talker", i8Var.V0());
            intent.putExtra("sns_landing_pages_xml", qVar.f347506z2);
            intent.putExtra("sns_landing_pages_share_thumb_url", i8Var.I0());
            intent.addFlags(268435456);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI.uxInfo", "open Ad ChattingItemAppMsg handleDefaultClickTo, selfUserName is " + nt0.w1.s() + ", extraData is " + pw3.l0.v(cVar.f315263k, i8Var.V0()), null);
            oq4.l.j(cVar.g(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
            return true;
        }
        mh4.f2 f2Var = (mh4.f2) qVar.x(mh4.f2.class);
        if (f2Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(f2Var.f305129b)) {
            ux6 ux6Var = new ux6();
            ux6Var.f412057d = f2Var.f305129b;
            ux6Var.f412058e = f2Var.f305130c;
            ux6Var.f412059f = f2Var.f305131d;
            ux6Var.f412060g = f2Var.f305132e;
            ux6Var.f412061h = f2Var.f305133f;
            ux6Var.f412062i = f2Var.f305142o;
            ux6Var.f412063m = f2Var.f305134g;
            ux6Var.f412064n = f2Var.f305135h;
            ux6Var.f412065o = f2Var.f305136i;
            ux6Var.f412066p = f2Var.f305137j;
            ux6Var.f412067q = f2Var.f305138k;
            ux6Var.f412068r = f2Var.f305139l;
            ux6Var.f412069s = f2Var.f305140m;
            ux6Var.f412070t = f2Var.f305141n;
            ux6Var.f412071u = f2Var.f305143p;
            ux6Var.f412073w = f2Var.f305145r;
            ux6Var.f412074x = f2Var.f305146s;
            ux6Var.f412076z = f2Var.f305148u;
            ux6Var.f412072v = f2Var.f305144q;
            mh4.l2.r(cVar.g(), h94.b0.q(ux6Var, 32, cVar.g().getString(R.string.fh3)));
            h94.d0.e(ux6Var, i8Var);
            return true;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, cVar.B() ? "groupmessage" : "singlemessage");
        String str2 = qVar.f347439j;
        PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVar.f347415d);
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", strAa);
        intent2.putExtra("webpageTitle", qVar.f347423f);
        String str3 = qVar.f347415d;
        if (str3 != null && ("wx751a1acca5688ba3".equals(str3) || "wxfbc915ff7c30e335".equals(qVar.f347415d) || "wx482a4001c37e2b74".equals(qVar.f347415d))) {
            Bundle bundle = new Bundle();
            bundle.putString("jsapi_args_appid", qVar.f347415d);
            intent2.putExtra("jsapiargs", bundle);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent2.putExtra("shortUrl", qVar.f347439j);
        } else {
            intent2.putExtra("shortUrl", str2);
        }
        intent2.putExtra("version_name", packageInfoG == null ? null : packageInfoG.versionName);
        intent2.putExtra("version_code", packageInfoG == null ? 0 : packageInfoG.versionCode);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347487v)) {
            intent2.putExtra("srcUsername", qVar.f347487v);
            intent2.putExtra("srcDisplayname", qVar.f347491w);
        }
        intent2.putExtra("msg_id", i8Var.getMsgId());
        intent2.putExtra("msg_talker", i8Var.V0());
        intent2.putExtra("KPublisherId", "msg_" + Long.toString(i8Var.P0()));
        intent2.putExtra("KAppId", qVar.f347415d);
        intent2.putExtra("geta8key_username", cVar.v());
        intent2.putExtra("pre_username", ssVar.a(cVar, i8Var));
        intent2.putExtra("from_scence", 2);
        intent2.putExtra("expid_str", com.tencent.mm.pluginsdk.model.app.t0.l(i8Var));
        intent2.putExtra("key_enable_teen_mode_check", true);
        intent2.putExtra("key_enable_fts_quick", true);
        i1.q(intent2, i8Var, qVar);
        int iA = nt0.e2.a(ssVar.a(cVar, i8Var), cVar.v());
        intent2.putExtra("prePublishId", "msg_" + Long.toString(i8Var.P0()));
        intent2.putExtra("preUsername", ssVar.a(cVar, i8Var));
        intent2.putExtra("preChatName", cVar.v());
        intent2.putExtra("preChatTYPE", iA);
        intent2.putExtra("preMsgIndex", 0);
        if (iA == 1) {
            i16 = 3;
        } else if (iA == 2) {
            i16 = 2;
        } else if (iA == 6 || iA == 7) {
            i16 = 5;
        }
        intent2.putExtra("share_report_pre_msg_url", qVar.f347439j);
        intent2.putExtra("share_report_pre_msg_title", qVar.f347423f);
        intent2.putExtra("share_report_pre_msg_desc", qVar.f347427g);
        intent2.putExtra("share_report_pre_msg_icon_url", qVar.f347499y);
        intent2.putExtra("share_report_pre_msg_appid", qVar.f347415d);
        intent2.putExtra("share_report_from_scene", i16);
        if (i16 == 5) {
            intent2.putExtra("share_report_biz_username", cVar.v());
        }
        oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent2, null);
        return true;
    }

    public static boolean c0(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16, String str, ss ssVar) {
        if (i16 != 19) {
            return false;
        }
        if (((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Sa(i8Var.V0())) {
            pz4.l.d(cVar, i8Var);
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("message_id", i8Var.getMsgId());
        intent.putExtra("message_talker", i8Var.V0());
        intent.putExtra("Retr_Security_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_Security_Msg_Talker", i8Var.V0());
        intent.putExtra("blacklist_file_md5", pz4.i0.a(i8Var));
        int iA = nt0.e2.a(str, cVar.v());
        intent.putExtra("prePublishId", "msg_" + Long.toString(i8Var.P0()));
        intent.putExtra("preUsername", str);
        intent.putExtra("preChatName", cVar.v());
        intent.putExtra("preChatTYPE", iA);
        intent.putExtra("msgUsername", cVar.f315263k);
        intent.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
        intent.putExtra("chatTypeForAppbrand", vt0.d.a(cVar.v()));
        com.tencent.mm.ui.chatting.l5.b(intent, cVar, i8Var);
        com.tencent.mm.modelstat.b.a(i8Var);
        oq4.l.j(cVar.g(), "record", ".ui.RecordMsgDetailUI", intent, null);
        return true;
    }

    public static boolean d0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        if (com.tencent.mm.ui.chatting.l5.i(cVar, qVar, i8Var, str)) {
            return true;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, StateEvent.Name.MESSAGE);
        String strAa2 = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347443k, StateEvent.Name.MESSAGE);
        PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVar.f347415d);
        com.tencent.mm.ui.chatting.l5.k(cVar, strAa, strAa2, packageInfoG == null ? null : packageInfoG.versionName, packageInfoG == null ? 0 : packageInfoG.versionCode, qVar.f347415d, true, i8Var.getMsgId(), i8Var.P0(), i8Var, qVar, str);
        return true;
    }

    public static boolean e0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347434h2) && com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347430g2)) {
            String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, cVar.B() ? "groupmessage" : "singlemessage");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strAa);
            intent.putExtra("webpageTitle", qVar.f347423f);
            intent.putExtra("shortUrl", qVar.f347439j);
            oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            return true;
        }
        String strV = cVar.v();
        String strA = ssVar.a(cVar, i8Var);
        Bundle bundle = new Bundle();
        if (cVar.B()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(i8Var.P0()));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strA);
        bundle.putBoolean("stat_kf_guide", bu0.a0.y0(i8Var));
        bundle.putInt("chat_type", vt0.d.a(cVar.v()));
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).sa(cVar.g(), cVar.v(), ssVar.a(cVar, i8Var), cVar.B(), qVar, bundle);
        return true;
    }

    public static boolean f0(rn0.q qVar, View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        String strDa;
        Intent intent;
        if (!com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            nf0.i.b(false, i8Var.P0(), i8Var.V0());
        }
        if (pw3.m0.d(qVar.f347506z2)) {
            Intent intent2 = new Intent();
            intent2.putExtra("sns_landig_pages_from_source", 5);
            intent2.putExtra("msg_id", i8Var.getMsgId());
            intent2.putExtra("msg_talker", i8Var.V0());
            intent2.putExtra("sns_landing_pages_xml", qVar.f347506z2);
            intent2.putExtra("sns_landing_pages_share_thumb_url", i8Var.I0());
            String strV = pw3.l0.v(cVar.f315263k, i8Var.V0());
            if (!TextUtils.isEmpty(strV)) {
                intent2.putExtra("sns_landing_pages_extra", strV);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI.uxInfo", "open Ad ChattingItemAppMsg handleUrlClickTo, selfUserName is " + nt0.w1.s() + ", extraData is " + strV, null);
            intent2.addFlags(268435456);
            oq4.l.j(cVar.g(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent2, null);
            com.tencent.mm.modelstat.n0.j(i8Var);
            return true;
        }
        mh4.f2 f2Var = (mh4.f2) qVar.x(mh4.f2.class);
        if (f2Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(f2Var.f305129b)) {
            ux6 ux6Var = new ux6();
            ux6Var.f412057d = f2Var.f305129b;
            ux6Var.f412058e = f2Var.f305130c;
            ux6Var.f412059f = f2Var.f305131d;
            ux6Var.f412060g = f2Var.f305132e;
            ux6Var.f412061h = f2Var.f305133f;
            ux6Var.f412062i = f2Var.f305142o;
            ux6Var.f412063m = f2Var.f305134g;
            ux6Var.f412064n = f2Var.f305135h;
            ux6Var.f412065o = f2Var.f305136i;
            ux6Var.f412066p = f2Var.f305137j;
            ux6Var.f412067q = f2Var.f305138k;
            ux6Var.f412068r = f2Var.f305139l;
            ux6Var.f412069s = f2Var.f305140m;
            ux6Var.f412070t = f2Var.f305141n;
            ux6Var.f412071u = f2Var.f305143p;
            ux6Var.f412073w = f2Var.f305145r;
            ux6Var.f412074x = f2Var.f305146s;
            ux6Var.f412076z = f2Var.f305148u;
            ux6Var.f412072v = f2Var.f305144q;
            mh4.l2.r(cVar.g(), h94.b0.q(ux6Var, 32, cVar.g().getString(R.string.fh3)));
            h94.d0.e(ux6Var, i8Var);
            return true;
        }
        String str = qVar.f347439j;
        if (str == null || str.equals("")) {
            return true;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, cVar.B() ? "groupmessage" : "singlemessage");
        String str2 = qVar.f347443k;
        int iA = nt0.e2.a(ssVar.a(cVar, i8Var), cVar.v());
        int intExtra = cVar.g().getIntent().getIntExtra("KOpenArticleSceneFromScene", iA == 2 ? e81.f.CTRL_INDEX : e81.j.CTRL_INDEX);
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(strAa)) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            String strA = rn0.f0.a(strAa, 1, intExtra, iCurrentTimeMillis);
            strDa = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).da(i8Var.P0(), i8Var);
            strAa = strA;
        } else {
            strDa = null;
        }
        PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVar.f347415d);
        Intent intent3 = new Intent();
        intent3.putExtra("rawUrl", strAa);
        String str3 = strAa;
        intent3.putExtra("webpageTitle", qVar.f347423f);
        intent3.putExtra("msgUsername", cVar.f315263k);
        intent3.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
        intent3.putExtra("KMsgType", i8Var.getType());
        intent3.putExtra("KAppMsgType", qVar.f347435i);
        intent3.putExtra("KShareTraceLastGMsgId", strDa);
        Bundle bundle = new Bundle();
        bundle.putString("key_snsad_statextstr", qVar.V1);
        String str4 = qVar.f347415d;
        if (str4 != null && ("wx751a1acca5688ba3".equals(str4) || "wxfbc915ff7c30e335".equals(qVar.f347415d) || "wx482a4001c37e2b74".equals(qVar.f347415d))) {
            bundle.putString("jsapi_args_appid", qVar.f347415d);
        }
        intent3.putExtra("jsapiargs", bundle);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent3.putExtra("shortUrl", qVar.f347439j);
        } else {
            intent3.putExtra("shortUrl", str2);
        }
        intent3.putExtra("version_name", packageInfoG == null ? null : packageInfoG.versionName);
        intent3.putExtra("version_code", packageInfoG == null ? 0 : packageInfoG.versionCode);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347487v)) {
            intent3.putExtra("srcUsername", qVar.f347487v);
            intent3.putExtra("srcDisplayname", qVar.f347491w);
        }
        intent3.putExtra("msg_id", i8Var.getMsgId());
        intent3.putExtra("msg_talker", i8Var.V0());
        i1.q(intent3, i8Var, qVar);
        intent3.putExtra("KPublisherId", "msg_" + Long.toString(i8Var.P0()));
        intent3.putExtra("KAppId", qVar.f347415d);
        intent3.putExtra("geta8key_username", cVar.v());
        intent3.putExtra("pre_username", ssVar.a(cVar, i8Var));
        intent3.putExtra("from_scence", 2);
        intent3.putExtra("prePublishId", "msg_" + Long.toString(i8Var.P0()));
        intent3.putExtra("preUsername", ssVar.a(cVar, i8Var));
        intent3.putExtra("preChatName", cVar.v());
        intent3.putExtra("preChatTYPE", iA);
        int i16 = 0;
        intent3.putExtra("preMsgIndex", 0);
        if (iA != 1) {
            intent = intent3;
            if (iA == 2) {
                i16 = 2;
            } else if (iA == 6 || iA == 7) {
                i16 = 5;
            }
        } else {
            intent = intent3;
            i16 = 3;
        }
        intent.putExtra("share_report_pre_msg_url", qVar.f347439j);
        intent.putExtra("share_report_pre_msg_title", qVar.f347423f);
        intent.putExtra("share_report_pre_msg_desc", qVar.f347427g);
        intent.putExtra("share_report_pre_msg_icon_url", qVar.f347499y);
        intent.putExtra("share_report_pre_msg_appid", qVar.f347415d);
        intent.putExtra("geta8key_scene", 1);
        intent.putExtra("share_report_from_scene", i16);
        if (i16 == 5) {
            intent.putExtra("share_report_biz_username", cVar.v());
        }
        rn0.f fVar = (rn0.f) qVar.x(rn0.f.class);
        int i17 = fVar != null ? fVar.f347255b : -1;
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, i17);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        intent.putExtra("msgUsername", cVar.f315263k);
        intent.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
        if (fVar == null || i17 != 16) {
            i1.h(qVar, cVar, intent);
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(3)) {
                if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(cVar.g(), str3, i17, false, 1, intExtra, intent)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgTo", "jump to TmplWebview", null);
                    return true;
                }
            }
            intent.putExtra("pay_chat_type", vt0.d.a(cVar.v()));
            oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            return true;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("biz_video_scene", 1);
        bundle2.putInt(com.tencent.mm.ui.l2.f195891a, intExtra);
        bundle2.putInt("geta8key_scene", 1);
        bundle2.putString("geta8key_username", cVar.v());
        bundle2.putString("webpageTitle", qVar.f347423f);
        if (f2Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(f2Var.f305129b)) {
            sk4.b.f357052a.d(f2Var.f305129b);
        }
        al1.a.a(cVar.g(), i8Var.getMsgId(), i8Var.V0(), i8Var.P0(), 0, bundle2);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.e02);
        a2 a2Var = new a2();
        a2Var.b(ziVar, false);
        ziVar.setTag(a2Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        String strJ;
        rn0.q qVarU2;
        int itemId = menuItem.getItemId();
        if (itemId != 103) {
            if (itemId == 111) {
                com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.t2$$w2
                    @Override // java.lang.Runnable
                    public final void run() {
                        rn0.q qVarU3;
                        t2 t2Var = this.f192607d;
                        nx4.c cVar2 = cVar;
                        com.tencent.mm.storage.i8 i8Var2 = i8Var;
                        if (i8Var2 != null) {
                            t2Var.getClass();
                            if (i8Var2.n2() && (qVarU3 = rn0.q.u(i8Var2.j())) != null) {
                                int i16 = qVarU3.f347435i;
                                if (i16 == 40) {
                                    tw4.e1.x(cVar2.g(), cVar2.g().getString(R.string.c96), "", cVar2.g().getString(R.string.l_e), null);
                                    return;
                                } else if (i16 == 33 && !com.tencent.mm.sdk.platformtools.i9.SessionAppbrand.k(cVar2.g(), null)) {
                                    return;
                                }
                            }
                        }
                        x1.d(cVar2, i8Var2, t2Var.w(cVar2, i8Var2), -1, null);
                    }
                });
                return false;
            }
            if (itemId == 114 && (strJ = i8Var.j()) != null && (qVarU2 = rn0.q.u(strJ)) != null) {
                int i16 = qVarU2.f347435i;
                if (i16 == 1) {
                    com.tencent.mm.ui.chatting.ac.g(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()), cVar.g());
                } else if (i16 == 2) {
                    com.tencent.mm.ui.chatting.ac.d(i8Var, cVar.g(), w(cVar, i8Var), cVar.B());
                } else if (i16 == 4) {
                    com.tencent.mm.ui.chatting.ac.h(i8Var, cVar.g());
                } else if (i16 == 5) {
                    com.tencent.mm.ui.chatting.ac.b(i8Var, nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()), cVar.g(), 128);
                } else if (i16 == 8) {
                    com.tencent.mm.ui.chatting.ac.c(i8Var, cVar.g());
                }
            }
            return false;
        }
        String strJ2 = i8Var.j();
        if (strJ2 != null && (qVarU = rn0.q.u(strJ2)) != null && qVarU.f347435i == 16) {
            GiftCardEvent giftCardEvent = new GiftCardEvent();
            String str = qVarU.R0;
            dl.zg zgVar = giftCardEvent.f51770g;
            zgVar.f214739a = str;
            zgVar.f214740b = i8Var.getMsgId();
            zgVar.f214741c = i8Var.V0();
            giftCardEvent.e();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0222  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(tw4.g4 r17, android.view.View r18, android.view.ContextMenu.ContextMenuInfo r19, com.tencent.mm.storage.i8 r20) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.t2.M(tw4.g4, android.view.View, android.view.ContextMenu$ContextMenuInfo, com.tencent.mm.storage.i8):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x00d2, code lost:
    
        if (r7 != 103) goto L200;
     */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01e8  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(android.view.View r28, nx4.c r29, com.tencent.mm.storage.i8 r30) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.t2.N(android.view.View, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        tw4.e1.z(cVar.g(), cVar.q().getString(R.string.b5h), "", cVar.q().getString(R.string.y2), cVar.q().getString(R.string.sg), new u2(this, i8Var, cVar), new v2(this));
    }

    @Override // tz4.a
    public boolean b() {
        boolean z16 = ny4.b.f315500a;
        return qy1.d.g().c(new RepairerConfigChatListAsyncBind_AppMsg()) == 1;
    }

    @Override // tz4.a
    public py4.c c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return new z1(cVar, i8Var);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:537:0x0283. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:472:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0961  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x09c4  */
    @Override // tz4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(final nx4.c r29, final com.tencent.mm.storage.i8 r30, final java.lang.String r31, tz4.w0 r32) {
        /*
            Method dump skipped, instructions count: 2736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.t2.d(nx4.c, com.tencent.mm.storage.i8, java.lang.String, tz4.w0):void");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        d(cVar, i8Var, str, tz4.w0.a((a2) g0Var));
    }
}
