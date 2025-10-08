package com.tencent.mm.storage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class d2 {

    /* renamed from: a */
    public static long f183310a;

    /* renamed from: b */
    public static String f183311b;

    /* renamed from: c */
    public static long f183312c;

    /* renamed from: d */
    public static Map f183313d;

    /* renamed from: e */
    public static long f183314e;

    /* renamed from: f */
    public static Map f183315f;

    public static final boolean a(y0 info) {
        Map mapO;
        kotlin.jvm.internal.o.g(info, "info");
        if (!info.F0() || (mapO = o(info)) == null) {
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "checkNewDyeingTemplate false", null);
        return false;
    }

    public static final boolean b() {
        y0 y0VarS0;
        Map mapO;
        long jO = com.tencent.mm.sdk.platformtools.r4.M("brandService").o("BizLastMsgId");
        return jO >= 0 || (y0VarS0 = bu0.x2.Sa().S0(jO, "msgId")) == null || !y0VarS0.F0() || (mapO = o(y0VarS0)) == null || com.tencent.mm.sdk.platformtools.x8.O((String) mapO.get(".msg.appmsg.mmreader.notify_msg.is_show_msg_count"), 1) == 1;
    }

    public static final String c(y0 info) {
        String str;
        kotlin.jvm.internal.o.g(info, "info");
        if (info.field_msgId == f183310a && (str = f183311b) != null) {
            kotlin.jvm.internal.o.d(str);
            return str;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(info.field_content, "avatar_url", null);
        if (mapC == null) {
            return "";
        }
        String str2 = (String) mapC.get(".avatar_url");
        String str3 = str2 != null ? str2 : "";
        f183311b = str3;
        f183310a = info.field_msgId;
        return str3;
    }

    public static final String d(y0 info) {
        Map mapI;
        String str;
        String str2;
        kotlin.jvm.internal.o.g(info, "info");
        t1 t1Var = new t1(info);
        String str3 = "";
        if (info.K0() || info.G0()) {
            mapI = i(info);
            str = ".msgsource.notify_msg.";
        } else if (info.F0()) {
            mapI = o(info);
            str = ".msg.appmsg.mmreader.notify_msg.";
        } else {
            mapI = null;
            str = "";
        }
        if (mapI != null && (str2 = (String) mapI.get(str.concat("box_digest"))) != null) {
            str3 = str2;
        }
        return (com.tencent.mm.sdk.platformtools.x8.K0(str3) && info.F0()) ? (String) t1Var.invoke() : str3;
    }

    public static final SpannableStringBuilder e(y0 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Map mapO = o(info);
        if (mapO == null || com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            return spannableStringBuilder;
        }
        u1 u1Var = new u1(mapO);
        StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.notify_msg.msg.item");
        sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
        String string = sb6.toString();
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(string + ".content"))) {
            spannableStringBuilder.append((CharSequence) u1Var.invoke(string));
        }
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder f(Context context, y0 info, int i16, di5.l getBitmapFromCache, di5.q imageLoadedCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(getBitmapFromCache, "getBitmapFromCache");
        kotlin.jvm.internal.o.g(imageLoadedCallback, "imageLoadedCallback");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Map mapO = o(info);
        if (mapO == null || com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            return spannableStringBuilder;
        }
        x1 x1Var = new x1(mapO, context, getBitmapFromCache, imageLoadedCallback, info);
        StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.notify_msg.msg.item");
        sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
        String string = sb6.toString();
        int i17 = 0;
        while (true) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(".content_list");
            sb7.append(i17 == 0 ? "" : Integer.valueOf(i17));
            String string2 = sb7.toString();
            if (com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(string2 + ".content"))) {
                return spannableStringBuilder;
            }
            SpannableString spannableString = (SpannableString) x1Var.invoke(string2);
            if (spannableString != null) {
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            i17++;
        }
    }

    public static final String g(y0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        Map mapI = i(info);
        if (mapI == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        String str = (String) mapI.get(".msgsource.notify_msg.title2");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(' ');
        String str2 = (String) mapI.get(".msgsource.notify_msg.action");
        sb6.append(str2 != null ? str2 : "");
        return sb6.toString();
    }

    public static final SpannableStringBuilder h(y0 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Map mapI = i(info);
        if (mapI == null || com.tencent.mm.sdk.platformtools.x8.K0((String) mapI.get(".msgsource.notify_msg.act"))) {
            return spannableStringBuilder;
        }
        y1 y1Var = new y1(mapI);
        StringBuilder sb6 = new StringBuilder(".msgsource.notify_msg.msg.item");
        sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
        String string = sb6.toString();
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) mapI.get(string + ".content"))) {
            spannableStringBuilder.append((CharSequence) y1Var.invoke(string));
        }
        return spannableStringBuilder;
    }

    public static final Map i(y0 y0Var) {
        Map map;
        long j16 = y0Var.field_msgId;
        if (j16 == f183314e && (map = f183315f) != null) {
            return map;
        }
        f183314e = j16;
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(y0Var.f250247J, "msgsource", null);
        f183315f = mapC;
        return mapC;
    }

    public static final int j(y0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(info.field_content, "msg", null);
        if (mapC == null) {
            return 0;
        }
        Object obj = (String) mapC.get(".msg.appmsg.mmreader.notify_msg.publisher_info.head_type");
        if (obj == null) {
            obj = 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.N(obj, 0);
    }

    public static final int k(y0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        Map mapO = o(info);
        if (mapO == null) {
            return 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.O((String) mapO.get(".msg.appmsg.mmreader.notify_msg.scene"), 0);
    }

    public static final String l(y0 info) {
        String str;
        kotlin.jvm.internal.o.g(info, "info");
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(info.field_content, "msg", null);
        return (mapC == null || (str = (String) mapC.get(".msg.appmsg.mmreader.notify_msg.notify_msg_id")) == null) ? "" : str;
    }

    public static final int m() {
        q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        p3 p3VarP = q3VarGa != null ? q3VarGa.p("officialaccounts") : null;
        if (p3VarP != null && p3VarP.g2(128)) {
            return p3VarP.g2(256) ? 2 : 3;
        }
        return 0;
    }

    public static final String n(y0 info) {
        String str;
        kotlin.jvm.internal.o.g(info, "info");
        Map mapO = o(info);
        return (mapO == null || (str = (String) mapO.get(".msg.appmsg.mmreader.notify_msg.publisher_username")) == null) ? "" : str;
    }

    public static final Map o(y0 y0Var) {
        Map map;
        long j16 = y0Var.field_msgId;
        if (j16 == f183312c && (map = f183313d) != null) {
            return map;
        }
        f183312c = j16;
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(y0Var.field_content, "msg", null);
        f183313d = mapC;
        return mapC;
    }

    public static final int p() {
        q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        p3 p3VarP = q3VarGa != null ? q3VarGa.p("officialaccounts") : null;
        if (p3VarP == null) {
            return 0;
        }
        return p3VarP.g1() <= 0 ? ((p3VarP.g2(8388608) || p3VarP.g2(2097152)) && p3VarP.i1() > 0) ? 1 : 0 : (p3VarP.g2(16) || p3VarP.g2(64)) ? 1 : 0;
    }

    public static final boolean q(i8 i8Var, String str) {
        if (i8Var == null) {
            return false;
        }
        if (!(i8Var.Z2())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "isDyeingTemplateToTimeline isTemplateMsg false", null);
            return false;
        }
        if (!d3.Z3(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "isDyeingTemplateToTimeline isMsgClusterNotifyMessage = false", null);
            return false;
        }
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (!(e0Var != null && ((oy1.e) e0Var).sa(iw1.d0.clicfg_open_dyeing_template_to_timeline, 1) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "isDyeingTemplateToTimeline open = false", null);
            return false;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "isDyeingTemplateToTimeline false", null);
            return false;
        }
        String str2 = (String) mapC.get(".msg.appmsg.mmreader.notify_msg.act");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "isDyeingTemplateToTimeline notifyMsg = %s", Boolean.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(str2)));
        return !com.tencent.mm.sdk.platformtools.x8.K0(str2);
    }

    public static final void r(y0 y0Var, Context context) {
        Map mapC;
        kotlin.jvm.internal.o.g(context, "context");
        if (y0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(y0Var.field_content) || !y0Var.F0() || (mapC = com.tencent.mm.sdk.platformtools.da.c(y0Var.field_content, "msg", null)) == null) {
            return;
        }
        z1 z1Var = new z1(y0Var, mapC, context);
        b2 b2Var = new b2(mapC, context, y0Var);
        c2 c2Var = new c2(mapC, y0Var, context);
        a2 a2Var = new a2(y0Var, mapC, context);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.notify_msg.act"), 0);
        if (iO == 1) {
            z1Var.invoke();
            return;
        }
        if (iO == 2) {
            b2Var.invoke();
            return;
        }
        if (iO == 3) {
            c2Var.invoke();
        } else if (iO != 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "unknow type", null);
        } else {
            a2Var.invoke();
        }
    }

    public static final void s(String str, int i16, int i17, long j16, int i18, int i19, int i26, int i27, String msgId, long j17, long j18) {
        kotlin.jvm.internal.o.g(msgId, "msgId");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17750, str, Integer.valueOf((int) (System.currentTimeMillis() / 1000)), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), msgId, Long.valueOf(j17), Long.valueOf(j18));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void t(com.tencent.mm.storage.y0 r4, int r5, android.widget.TextView r6) {
        /*
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r6, r0)
            java.util.Map r4 = i(r4)
            if (r4 == 0) goto L7d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ".msgsource.notify_msg.msg.item"
            r0.<init>(r1)
            if (r5 != 0) goto L1d
            java.lang.String r5 = ""
            goto L21
        L1d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
        L21:
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = ".max_line_count"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2 = 0
            java.lang.String r3 = "MicroMsg.BizTimeLineStorageLogicExKt"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L7d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            r5 = 2
            int r4 = com.tencent.mm.sdk.platformtools.x8.O(r4, r5)
            goto L7e
        L7d:
            r4 = 0
        L7e:
            if (r4 != 0) goto L83
            r4 = 2147483647(0x7fffffff, float:NaN)
        L83:
            r6.setMaxLines(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.d2.t(com.tencent.mm.storage.y0, int, android.widget.TextView):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void u(com.tencent.mm.storage.y0 r4, int r5, android.widget.TextView r6) {
        /*
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r6, r0)
            java.util.Map r4 = o(r4)
            if (r4 == 0) goto L7d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ".msg.appmsg.mmreader.notify_msg.msg.item"
            r0.<init>(r1)
            if (r5 != 0) goto L1d
            java.lang.String r5 = ""
            goto L21
        L1d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
        L21:
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = ".max_line_count"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2 = 0
            java.lang.String r3 = "MicroMsg.BizTimeLineStorageLogicExKt"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L7d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            r5 = 2
            int r4 = com.tencent.mm.sdk.platformtools.x8.O(r4, r5)
            goto L7e
        L7d:
            r4 = 0
        L7e:
            if (r4 != 0) goto L83
            r4 = 2147483647(0x7fffffff, float:NaN)
        L83:
            r6.setMaxLines(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.d2.u(com.tencent.mm.storage.y0, int, android.widget.TextView):void");
    }

    public static final boolean v(String str, y0 y0Var) {
        kotlin.jvm.internal.o.d(y0Var);
        int iJ = j(y0Var);
        if (nt0.b2.E(str)) {
            if (iJ != 0 && iJ != 1) {
                return false;
            }
        } else if (iJ != 1) {
            return false;
        }
        return true;
    }
}
