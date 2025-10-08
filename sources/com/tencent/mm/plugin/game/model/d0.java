package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.x20;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static GameTabData2 f131825a;

    public static String a(String str, e1 e1Var, Intent intent, boolean z16) {
        if (e1Var != null && !((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().b()) {
            e1Var.y0();
            if (intent != null && !intent.hasExtra("game_pre_inject_data")) {
                intent.putExtra("game_pre_inject_data", e1Var.G2.f131922a);
            }
            h0 h0Var = e1Var.f131850i2;
            if (!x8.K0(h0Var.f131888a)) {
                if (z16) {
                    List list = h0Var.f131892e;
                    if (!x8.L0(list)) {
                        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
                        x20 x20Var = wepkgNotifyEvent.f52338g;
                        x20Var.f214538a = 8;
                        x20Var.f214544g = 1;
                        x20Var.f214545h = list;
                        wepkgNotifyEvent.e();
                    }
                }
                str = b(str, "h5FloatLayer=1");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameEntranceChecker", "after checking float, url = %s", str);
            }
            o0 o0Var = e1Var.f131867z2;
            if (!x8.K0(o0Var.f131954a)) {
                if (z16) {
                    List list2 = o0Var.f131955b;
                    if (!x8.L0(list2)) {
                        WepkgNotifyEvent wepkgNotifyEvent2 = new WepkgNotifyEvent();
                        x20 x20Var2 = wepkgNotifyEvent2.f52338g;
                        x20Var2.f214538a = 8;
                        x20Var2.f214544g = 1;
                        x20Var2.f214545h = list2;
                        wepkgNotifyEvent2.e();
                    }
                }
                try {
                    str = b(str, "h5BannerId=" + eo.r0.b(o0Var.f131954a, rv.f32703b));
                } catch (UnsupportedEncodingException unused) {
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameEntranceChecker", "after checking banner, url = %s", str);
            }
            p0 p0Var = e1Var.Y1;
            if (!x8.K0(p0Var.f131967b) && !x8.K0(p0Var.f131966a) && !x8.K0(p0Var.f131968c)) {
                str = b(str, "hasBubble=1");
            }
            str = b(b(str, "localMsgId=" + e1Var.field_msgId), "gameMsgId=" + e1Var.field_gameMsgId);
            if (!x8.K0(e1Var.O2)) {
                try {
                    str = b(str, "business_data=" + URLEncoder.encode(e1Var.O2, ProtocolPackage.ServerEncoding));
                } catch (UnsupportedEncodingException unused2) {
                }
            }
            if (com.tencent.mm.plugin.game.commlib.i.k() != null && com.tencent.mm.plugin.game.commlib.i.k().f386692h) {
                q0 q0Var = e1Var.W1;
                if (q0Var.f131982h == 1 && !x8.K0(q0Var.f131981g)) {
                    str = b(str, "fromReddotExternPage=1");
                }
            }
        }
        if (intent == null || !intent.hasExtra("key_game_url_ext_param")) {
            return str;
        }
        try {
            return b(str, "fromGameParam=" + eo.r0.b(intent.getStringExtra("key_game_url_ext_param"), rv.f32703b));
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameEntranceChecker", e16.getMessage(), null);
            return str;
        }
    }

    public static String b(String str, String str2) {
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        if (query != null) {
            str2 = query + "&" + str2;
        }
        try {
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), str2, uri.getFragment()).toString();
        } catch (URISyntaxException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameEntranceChecker", e16, "", new Object[0]);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Intent r4, java.lang.String r5, boolean r6, com.tencent.mm.plugin.game.model.e1 r7, int r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "geta8key_scene"
            r1 = 32
            r4.putExtra(r0, r1)
            java.lang.String r0 = "KPublisherId"
            r4.putExtra(r0, r5)
            java.lang.String r5 = "game_check_float"
            r4.putExtra(r5, r6)
            if (r6 == 0) goto L8e
            if (r7 == 0) goto L8e
            r7.y0()
            r5 = 1
            com.tencent.mm.plugin.game.model.h0 r6 = r7.f131850i2
            if (r6 == 0) goto L8b
            java.lang.String r0 = r6.f131888a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L8b
            com.tencent.mm.plugin.game.luggage.GameFloatLayerInfo r0 = new com.tencent.mm.plugin.game.luggage.GameFloatLayerInfo
            r0.<init>()
            java.lang.String r1 = r6.f131888a
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r2 != 0) goto L5e
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto L39
            goto L5e
        L39:
            android.net.Uri r9 = android.net.Uri.parse(r9)
            java.lang.String r2 = "nav_color"
            java.lang.String r9 = r9.getQueryParameter(r2)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r2 == 0) goto L4b
            goto L5e
        L4b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "nav_color="
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            java.lang.String r1 = b(r1, r9)
        L5e:
            r0.f131064d = r1
            boolean r9 = r6.f131889b
            r0.f131065e = r9
            int r9 = r6.f131890c
            if (r9 == r5) goto L75
            r1 = 2
            if (r9 == r1) goto L73
            r1 = 3
            if (r9 == r1) goto L75
            r1 = 4
            if (r9 == r1) goto L73
            r9 = -1
            goto L76
        L73:
            r9 = r5
            goto L76
        L75:
            r9 = 0
        L76:
            r0.f131066f = r9
            com.tencent.mm.plugin.game.luggage.GameWebViewLaunchParams r9 = new com.tencent.mm.plugin.game.luggage.GameWebViewLaunchParams
            r9.<init>()
            r9.f131077d = r0
            java.lang.String r0 = "launchParams"
            r4.putExtra(r0, r9)
            java.lang.String r9 = "game_float_layer_url"
            java.lang.String r6 = r6.f131888a
            r4.putExtra(r9, r6)
        L8b:
            f(r7, r8, r5)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.d0.c(android.content.Intent, java.lang.String, boolean, com.tencent.mm.plugin.game.model.e1, int, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c1 A[Catch: JSONException -> 0x02f2, TRY_ENTER, TryCatch #1 {JSONException -> 0x02f2, blocks: (B:131:0x0265, B:133:0x0274, B:135:0x0281, B:136:0x0291, B:138:0x0298, B:140:0x02a0, B:153:0x02c1, B:154:0x02d6, B:149:0x02b6), top: B:225:0x0265 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d6 A[Catch: JSONException -> 0x02f2, TRY_LEAVE, TryCatch #1 {JSONException -> 0x02f2, blocks: (B:131:0x0265, B:133:0x0274, B:135:0x0281, B:136:0x0291, B:138:0x0298, B:140:0x02a0, B:153:0x02c1, B:154:0x02d6, B:149:0x02b6), top: B:225:0x0265 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0 A[PHI: r10
  0x00a0: PHI (r10v1 int) = (r10v0 int), (r10v0 int), (r10v2 int) binds: [B:17:0x0050, B:19:0x0058, B:244:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0 A[Catch: JSONException -> 0x00c7, TRY_LEAVE, TryCatch #3 {JSONException -> 0x00c7, blocks: (B:40:0x00b3, B:42:0x00c0), top: B:228:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(android.app.Activity r37, android.content.Intent r38) {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.d0.d(android.app.Activity, android.content.Intent):boolean");
    }

    public static void e(Context context, Intent intent, String str, boolean z16, e1 e1Var, int i16) {
        intent.putExtra("geta8key_scene", 32);
        intent.putExtra("KPublisherId", str);
        intent.putExtra("game_check_float", z16);
        if (z16 && e1Var != null) {
            e1Var.y0();
            h0 h0Var = e1Var.f131850i2;
            if (h0Var.f131891d) {
                intent.putExtra("game_transparent_float_url", h0Var.f131888a);
            }
            intent.putExtra("game_sourceScene", i16);
            intent.putExtra("game_float_layer_url", h0Var.f131888a);
        }
        aw2.f.E(intent, context);
    }

    public static void f(e1 e1Var, int i16, int i17) {
        e1 e1VarK;
        if (e1Var != null) {
            e1VarK = e1Var;
        } else {
            e1VarK = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().k();
            if (e1VarK == null) {
                return;
            }
        }
        e1VarK.y0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameEntranceChecker", "float layer report", null);
        if (!x8.K0(e1VarK.f131850i2.f131888a)) {
            com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 10, 1006, 1, 1, 0, e1VarK.field_appId, i16, e1VarK.L2, e1VarK.field_gameMsgId, e1VarK.M2, com.tencent.mm.game.report.l.a("resource", String.valueOf(e1VarK.W1.f131975a), e1VarK.N2, null));
            if (i17 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 16L, 1L, false);
            } else if (i17 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 17L, 1L, false);
            }
            e1VarK.field_isRead = true;
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().update(e1VarK, new String[0]);
        }
        ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().f();
    }

    public static void g(int i16, boolean z16, String str, int i17) {
        e1 e1VarL = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().l();
        HashMap map = new HashMap();
        if (z16) {
            map.put("luggage", "1");
        }
        if (str != null) {
            map.put("entrance_url", str);
        }
        a2 a2VarFa = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa();
        if (a2VarFa != null && a2VarFa.b()) {
            e1VarL = null;
        }
        if (e1VarL == null) {
            map.put("function_type", "resource");
            map.put("function_value", String.valueOf(0));
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, i16, 0, wv2.a.d(map));
        } else {
            e1VarL.y0();
            map.put("reddot_strategy", com.tencent.mm.plugin.game.commlib.util.d.a() ? "1" : "0");
            map.put("channel", Integer.toString(e1VarL.field_channel));
            com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, i16, 0, e1VarL.field_appId, i17, e1VarL.L2, e1VarL.field_gameMsgId, e1VarL.M2, com.tencent.mm.game.report.l.a("resource", String.valueOf(e1VarL.W1.f131975a), e1VarL.N2, map));
            ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().c(n1.GAME_REDDOT_EXIT_USER_CLICK);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 3L, 1L, false);
        }
    }
}
