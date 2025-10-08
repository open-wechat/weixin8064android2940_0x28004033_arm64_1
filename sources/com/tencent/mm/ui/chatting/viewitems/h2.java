package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.asyncbind.RepairerConfigChatListAsyncBind_AppMsg;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import wq4.ja6;
import wq4.ux6;

/* loaded from: classes7.dex */
public class h2 extends a0 implements tz4.a {

    /* renamed from: s */
    public nx4.c f191182s;

    /* renamed from: t */
    public com.tencent.mm.ui.chatting.v5 f191183t;

    /* renamed from: u */
    public com.tencent.mm.ui.chatting.y5 f191184u;

    /* renamed from: v */
    public com.tencent.mm.ui.chatting.w5 f191185v;

    /* renamed from: w */
    public com.tencent.mm.ui.chatting.z5 f191186w;

    /* JADX WARN: Removed duplicated region for block: B:122:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Z(rn0.q r16, nx4.c r17, com.tencent.mm.storage.i8 r18, com.tencent.mm.ui.chatting.viewitems.ss r19) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.h2.Z(rn0.q, nx4.c, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.viewitems.ss):boolean");
    }

    public static boolean a0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.G) || com.tencent.mm.sdk.platformtools.x8.K0(aVar.I)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgFrom", "hy: no remote url provided. treat as default", null);
            return false;
        }
        String str = aVar.G;
        String str2 = aVar.E;
        String str3 = com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347161J) ? qVar.f347427g : aVar.f347161J;
        String str4 = aVar.H;
        String str5 = qVar.f347434h2;
        String str6 = aVar.I;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFrom", "hy: request start videoUrl: %s, localPath: %s, videoDesc: %s, videoButtonText: %s, appid: %s, videoThumbUrl: %s", str, str2, str3, str4, str5, str6);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(com.tencent.mm.storage.d3.E4(cVar.v()) ? 2 : 1);
        objArr[1] = str5;
        objArr[2] = 1;
        objArr[3] = 1;
        g0Var.c(17608, objArr);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgFrom", "hy: video msg invalid!!", null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("key_chatting_wording", str3);
            bundle.putString("key_chatting_text", str4);
            bundle.putString("key_chatting_appid", str5);
            bundle.putLong("key_msg_id", i8Var.getMsgId());
            bundle.putString("key_talker_username", cVar.v());
            bundle.putString("key_sender_username", ssVar.a(cVar, i8Var));
            i1.e(cVar, str, str2, str6, true, bundle);
        }
        return true;
    }

    public static boolean b0(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16, String str, String str2, ss ssVar) {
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
        intent.putExtra("big_appmsg", z16);
        intent.putExtra("blacklist_file_md5", pz4.i0.a(i8Var));
        int iA = nt0.e2.a(str2, cVar.v());
        intent.putExtra("prePublishId", "msg_" + Long.toString(i8Var.P0()));
        intent.putExtra("preUsername", str2);
        intent.putExtra("preChatName", cVar.v());
        intent.putExtra("preChatTYPE", iA);
        intent.putExtra("msgUsername", str);
        intent.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
        intent.putExtra("chatTypeForAppbrand", vt0.d.a(cVar.v()));
        com.tencent.mm.ui.chatting.l5.b(intent, cVar, i8Var);
        com.tencent.mm.modelstat.b.a(i8Var);
        oq4.l.j(cVar.g(), "record", ".ui.RecordMsgDetailUI", intent, null);
        return true;
    }

    public static boolean c0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        if (gp.b.C(cVar.g()) || gp.b.v(cVar.g()) || gp.b.e(cVar.g())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFrom", "Voip is running, can't do this", null);
            return true;
        }
        if (com.tencent.mm.ui.chatting.l5.i(cVar, qVar, i8Var, str)) {
            return true;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, StateEvent.Name.MESSAGE);
        String strAa2 = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347443k, StateEvent.Name.MESSAGE);
        PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVar.f347415d);
        com.tencent.mm.ui.chatting.l5.k(cVar, strAa, strAa2, packageInfoG != null ? packageInfoG.versionName : null, packageInfoG == null ? 0 : packageInfoG.versionCode, qVar.f347415d, true, i8Var.getMsgId(), i8Var.P0(), i8Var, qVar, str);
        return true;
    }

    public static boolean d0(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        com.tencent.mm.ui.tools.wb wbVar = com.tencent.mm.ui.tools.wb.f197498a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "open appBrand", null);
        wbVar.b(false);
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

    public static boolean e0(rn0.q qVar, View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        Intent intent;
        String strDa;
        Intent intent2;
        String str = qVar.f347439j;
        if (str == null || str.equals("")) {
            return false;
        }
        if (!com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            nf0.i.b(true, i8Var.P0(), i8Var.V0());
        }
        if (pw3.m0.d(qVar.f347506z2)) {
            Intent intent3 = new Intent();
            intent3.putExtra("sns_landig_pages_from_source", 5);
            intent3.putExtra("msg_id", i8Var.getMsgId());
            intent3.putExtra("msg_talker", i8Var.V0());
            intent3.putExtra("sns_landing_pages_xml", qVar.f347506z2);
            intent3.putExtra("sns_landing_pages_share_thumb_url", i8Var.I0());
            String strV = pw3.l0.v(qVar.H, i8Var.V0());
            if (!TextUtils.isEmpty(strV)) {
                intent3.putExtra("sns_landing_pages_extra", strV);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI.uxInfo", "open Ad ChattingItemAppMsg handleUrlClickFrom, selfUserName is " + nt0.w1.s() + ", extraData is " + strV, null);
            intent3.addFlags(268435456);
            oq4.l.j(cVar.g(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent3, null);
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
            ja6 ja6VarQ = h94.b0.q(ux6Var, 32, cVar.g().getString(R.string.fh3));
            h94.d0.e(ux6Var, i8Var);
            mh4.l2.r(cVar.g(), ja6VarQ);
            return true;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, cVar.B() ? "groupmessage" : "singlemessage");
        String str2 = qVar.f347439j;
        PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVar.f347415d);
        Intent intent4 = new Intent();
        int intExtra = cVar.g().getIntent().getIntExtra("KOpenArticleSceneFromScene", 10000);
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(strAa)) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            strAa = rn0.f0.a(strAa, 1, intExtra, iCurrentTimeMillis);
            intent = intent4;
            strDa = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).da(i8Var.P0(), i8Var);
        } else {
            intent = intent4;
            strDa = null;
        }
        intent.putExtra("rawUrl", strAa);
        intent.putExtra("webpageTitle", qVar.f347423f);
        intent.putExtra("KShareTraceLastGMsgId", strDa);
        String str3 = qVar.f347415d;
        if (str3 != null && ("wx751a1acca5688ba3".equals(str3) || "wxfbc915ff7c30e335".equals(qVar.f347415d) || "wx482a4001c37e2b74".equals(qVar.f347415d))) {
            Bundle bundle = new Bundle();
            bundle.putString("jsapi_args_appid", qVar.f347415d);
            intent.putExtra("jsapiargs", bundle);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("shortUrl", qVar.f347439j);
        } else {
            intent.putExtra("shortUrl", str2);
        }
        intent.putExtra("version_name", packageInfoG == null ? null : packageInfoG.versionName);
        intent.putExtra("version_code", packageInfoG == null ? 0 : packageInfoG.versionCode);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347487v)) {
            intent.putExtra("srcUsername", qVar.f347487v);
            intent.putExtra("srcDisplayname", qVar.f347491w);
        }
        intent.putExtra("msg_id", i8Var.getMsgId());
        intent.putExtra("msg_talker", i8Var.V0());
        intent.putExtra("KPublisherId", "msg_" + Long.toString(i8Var.P0()));
        intent.putExtra("KAppId", qVar.f347415d);
        intent.putExtra("geta8key_username", cVar.v());
        intent.putExtra("pre_username", ssVar.a(cVar, i8Var));
        int i16 = 2;
        intent.putExtra("from_scence", 2);
        intent.putExtra("expid_str", com.tencent.mm.pluginsdk.model.app.t0.l(i8Var));
        intent.putExtra("msgUsername", qVar.H);
        intent.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
        intent.putExtra("KMsgType", i8Var.getType());
        intent.putExtra("KAppMsgType", qVar.f347435i);
        int iA = nt0.e2.a(ssVar.a(cVar, i8Var), cVar.v());
        intent.putExtra("prePublishId", "msg_" + Long.toString(i8Var.P0()));
        intent.putExtra("preUsername", ssVar.a(cVar, i8Var));
        intent.putExtra("preChatName", cVar.v());
        intent.putExtra("preChatTYPE", iA);
        intent.putExtra("preMsgIndex", 0);
        if (iA == 1) {
            i16 = 3;
        } else if (iA != 2) {
            i16 = (iA == 6 || iA == 7) ? 5 : 0;
        }
        intent.putExtra("share_report_pre_msg_url", qVar.f347439j);
        intent.putExtra("share_report_pre_msg_title", qVar.f347423f);
        intent.putExtra("share_report_pre_msg_desc", qVar.f347427g);
        intent.putExtra("share_report_pre_msg_icon_url", qVar.f347499y);
        intent.putExtra("share_report_pre_msg_appid", qVar.f347415d);
        intent.putExtra("share_report_from_scene", i16);
        intent.putExtra("geta8key_scene", 1);
        if (i16 == 5) {
            intent.putExtra("share_report_biz_username", cVar.v());
        }
        rn0.f fVar = (rn0.f) qVar.x(rn0.f.class);
        int i17 = fVar != null ? fVar.f347255b : -1;
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, i17);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        i1.h(qVar, cVar, intent);
        intent.addFlags(536870912);
        i1.q(intent, i8Var, qVar);
        if (fVar == null || i17 != 16) {
            a0.O(cVar, i8Var, 0);
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(3)) {
                intent2 = intent;
                if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(cVar.g(), strAa, i17, false, 1, intExtra, intent2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFrom", "jump to TmplWebview", null);
                    return true;
                }
            } else {
                intent2 = intent;
            }
            oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent2, null);
            return true;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("biz_video_scene", 1);
        bundle2.putInt(com.tencent.mm.ui.l2.f195891a, intExtra);
        bundle2.putInt("geta8key_scene", 1);
        bundle2.putString("geta8key_username", cVar.v());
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
        View ziVar = new zi(layoutInflater, R.layout.dzp);
        a2 a2Var = new a2();
        a2Var.b(ziVar, true);
        ziVar.setTag(a2Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var) {
        String strJ;
        rn0.q qVarU;
        int itemId = menuItem.getItemId();
        if (itemId == 111) {
            if (com.tencent.mm.ui.chatting.q9.a(i8Var)) {
                com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.h2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        h2 h2Var = this.f191187d;
                        nx4.c cVar2 = cVar;
                        com.tencent.mm.storage.i8 i8Var2 = i8Var;
                        x1.d(cVar2, i8Var2, h2Var.w(cVar2, i8Var2), -1, null);
                    }
                });
                return false;
            }
            tw4.e1.x(cVar.g(), cVar.g().getString(R.string.c96), "", cVar.g().getString(R.string.l_e), null);
            return false;
        }
        if (itemId == 114 && (strJ = i8Var.j()) != null && (qVarU = rn0.q.u(strJ)) != null) {
            int i16 = qVarU.f347435i;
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

    /* JADX WARN: Removed duplicated region for block: B:131:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x010e  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(tw4.g4 r15, android.view.View r16, android.view.ContextMenu.ContextMenuInfo r17, com.tencent.mm.storage.i8 r18) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.h2.M(tw4.g4, android.view.View, android.view.ContextMenu$ContextMenuInfo, com.tencent.mm.storage.i8):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02fe  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(android.view.View r27, nx4.c r28, com.tencent.mm.storage.i8 r29) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.h2.N(android.view.View, nx4.c, com.tencent.mm.storage.i8):boolean");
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

    /* JADX WARN: Failed to find 'out' block for switch in B:611:0x0330. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:627:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:835:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:844:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:852:0x0a65  */
    @Override // tz4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(final nx4.c r30, final com.tencent.mm.storage.i8 r31, final java.lang.String r32, tz4.w0 r33) {
        /*
            Method dump skipped, instructions count: 2894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.h2.d(nx4.c, com.tencent.mm.storage.i8, java.lang.String, tz4.w0):void");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new y1(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        d(cVar, i8Var, str, tz4.w0.a((a2) g0Var));
    }
}
