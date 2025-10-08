package fk2;

import com.tencent.mm.autogen.mmdata.rpt.DiscoveryTabsRedDotImpClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotPushDropStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedDotFakeClickClearStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.protocal.protobuf.FinderTipsShowDiscoveryExtInfo;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.h9;
import wq4.a46;
import wq4.al2;
import wq4.hj0;
import wq4.ij0;
import wq4.kr2;
import wq4.l70;
import wq4.lk2;
import wq4.lq2;
import wq4.m70;
import wq4.n50;
import wq4.o50;
import wq4.p50;
import wq4.qa;
import wq4.xc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class q2 {

    /* renamed from: a */
    public static final q2 f230565a = new q2();

    /* renamed from: b */
    public static String f230566b = "";

    public static void g(q2 q2Var, String currUI, ra ctrInfo, kr2 showInfo, int i16, String str, int i17, String str2, String str3, int i18, h9 h9Var, int i19, Object obj) throws JSONException {
        String contextId = (i19 & 16) != 0 ? "" : str;
        int i26 = (i19 & 32) != 0 ? 0 : i17;
        String clickTabContextId = (i19 & 64) != 0 ? "" : str2;
        String clickSubTabContextid = (i19 & 128) != 0 ? "" : str3;
        int i27 = (i19 & 256) != 0 ? 0 : i18;
        h9 dslRenderInfo = (i19 & 512) != 0 ? new h9(null, 0, false, null, 0, null, null, 127, null) : h9Var;
        q2Var.getClass();
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(clickSubTabContextid, "clickSubTabContextid");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        al2 al2Var = new al2();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        al2Var.set(0, strYa != null ? strYa : "");
        al2Var.set(1, contextId);
        al2Var.set(2, clickTabContextId);
        h(q2Var, currUI, ctrInfo, showInfo, i16, al2Var, i26, 0, clickSubTabContextid, i27, 0, null, 0, dslRenderInfo, 3648, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02a8 A[LOOP:0: B:271:0x02a2->B:273:0x02a8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x072f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(fk2.q2 r31, java.lang.String r32, com.tencent.mm.plugin.finder.extension.reddot.ra r33, wq4.kr2 r34, int r35, wq4.al2 r36, int r37, int r38, java.lang.String r39, int r40, int r41, java.lang.String r42, int r43, pp2.h9 r44, int r45, java.lang.Object r46) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.q2.h(fk2.q2, java.lang.String, com.tencent.mm.plugin.finder.extension.reddot.ra, wq4.kr2, int, wq4.al2, int, int, java.lang.String, int, int, java.lang.String, int, pp2.h9, int, java.lang.Object):void");
    }

    public static void i(q2 q2Var, String currUI, ra ctrInfo, kr2 showInfo, int i16, al2 al2Var, int i17, String str, int i18, int i19, int i26, Object obj) throws JSONException {
        al2 al2Var2 = (i26 & 16) != 0 ? null : al2Var;
        int i27 = (i26 & 32) != 0 ? 0 : i17;
        String title = (i26 & 64) != 0 ? "" : str;
        int i28 = (i26 & 128) != 0 ? 0 : i18;
        int i29 = (i26 & 256) != 0 ? 0 : i19;
        q2Var.getClass();
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(title, "title");
        h(q2Var, currUI, ctrInfo, showInfo, i16, al2Var2, i29, i28, "", i27, 0, title, 0, null, 6656, null);
    }

    public static void j(q2 q2Var, ra ctrInfo, kr2 showInfo, int i16, int i17, String whiteListReddotList, String overwriteTipsId, int i18, Object obj) throws JSONException {
        if ((i18 & 8) != 0) {
            i17 = 2;
        }
        if ((i18 & 16) != 0) {
            whiteListReddotList = "";
        }
        if ((i18 & 32) != 0) {
            overwriteTipsId = "";
        }
        q2Var.getClass();
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(whiteListReddotList, "whiteListReddotList");
        kotlin.jvm.internal.o.g(overwriteTipsId, "overwriteTipsId");
        RedDotFakeClickClearStruct redDotFakeClickClearStruct = new RedDotFakeClickClearStruct();
        redDotFakeClickClearStruct.f56970d = ctrInfo.field_ctrInfo.f404135e;
        redDotFakeClickClearStruct.f56971e = showInfo.f403372d;
        redDotFakeClickClearStruct.f56972f = i16;
        redDotFakeClickClearStruct.f56973g = redDotFakeClickClearStruct.b("RedDotTipsID", ctrInfo.field_tipsId, true);
        redDotFakeClickClearStruct.f56974h = redDotFakeClickClearStruct.b("RedDotShowInfoPath", showInfo.f403377i, true);
        redDotFakeClickClearStruct.f56975i = i17;
        redDotFakeClickClearStruct.f56976j = redDotFakeClickClearStruct.b("WhiteListReddotList", whiteListReddotList, true);
        redDotFakeClickClearStruct.f56977k = redDotFakeClickClearStruct.b("OverwriteRedDotTipsID", overwriteTipsId, true);
        redDotFakeClickClearStruct.f56978l = kc.c();
        JSONObject json = ctrInfo.c1().toJSON();
        json.put("object_id", ah0.v.t(ctrInfo.c1().getLong(0)));
        String string = json.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        redDotFakeClickClearStruct.f56979m = redDotFakeClickClearStruct.b("RedDotShowInfoExt", wk5.i0.r(string, ",", ";", false), true);
        redDotFakeClickClearStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(redDotFakeClickClearStruct);
    }

    public static /* synthetic */ void l(q2 q2Var, ra raVar, kr2 kr2Var, int i16, String str, long j16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i17 & 16) != 0) {
            j16 = 0;
        }
        q2Var.k(raVar, kr2Var, i16, str2, j16);
    }

    public static void m(q2 q2Var, lk2 ctrlInfo, kr2 showInfo, int i16, String str, long j16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            str = "";
        }
        if ((i17 & 16) != 0) {
            j16 = 0;
        }
        q2Var.getClass();
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        FinderRedDotPushDropStruct finderRedDotPushDropStruct = new FinderRedDotPushDropStruct();
        finderRedDotPushDropStruct.f54891d = ctrlInfo.f404135e;
        finderRedDotPushDropStruct.f54892e = finderRedDotPushDropStruct.b("RedDotTipsID", ctrlInfo.f404138h, true);
        finderRedDotPushDropStruct.f54893f = finderRedDotPushDropStruct.b("RedDotShowInfoPath", showInfo.f403377i, true);
        finderRedDotPushDropStruct.f54894g = finderRedDotPushDropStruct.b("RedDotShowInfoParentPath", showInfo.f403378m, true);
        ra raVar = new ra();
        raVar.y0(ctrlInfo);
        finderRedDotPushDropStruct.f54896i = finderRedDotPushDropStruct.b("objectId", ah0.v.t(raVar.c1().getLong(0)), true);
        finderRedDotPushDropStruct.f54897j = finderRedDotPushDropStruct.b(gl.d4.COL_USERNAME, raVar.c1().getString(3), true);
        String string = raVar.c1().toJSON().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderRedDotPushDropStruct.f54898k = finderRedDotPushDropStruct.b("reportExtInfo", wk5.i0.r(string, ",", ";", false), true);
        finderRedDotPushDropStruct.f54899l = i16;
        if (x8.K0(str)) {
            str = f230566b;
        }
        finderRedDotPushDropStruct.f54900m = finderRedDotPushDropStruct.b("ContextID", str, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        finderRedDotPushDropStruct.f54903p = finderRedDotPushDropStruct.b("sessionId", strYa != null ? strYa : "", true);
        finderRedDotPushDropStruct.f54904q = j16;
        finderRedDotPushDropStruct.f54902o = kc.c();
        finderRedDotPushDropStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderRedDotPushDropStruct);
    }

    public final String a(kr2 kr2Var, h9 h9Var, String str) {
        String string;
        lq2 lq2Var;
        LinkedList linkedList;
        String str2;
        p50 p50Var;
        o50 o50Var;
        String str3;
        p50 p50Var2;
        p50 p50Var3;
        o50 o50Var2;
        lq2 lq2Var2;
        LinkedList linkedList2;
        String str4;
        p50 p50Var4;
        o50 o50Var3;
        String str5;
        p50 p50Var5;
        p50 p50Var6;
        o50 o50Var4;
        m70 m70Var = h9Var.f329471a;
        if (!x8.K0(str)) {
            return str;
        }
        if (kr2Var.f403372d != 999) {
            return kr2Var.f403374f;
        }
        CharSequence charSequence = h9Var.f329474d;
        if (charSequence.length() > 0) {
            return charSequence.toString();
        }
        if (p2.f230551a[m70Var.ordinal()] == 1) {
            StringBuilder sb6 = new StringBuilder();
            l70 l70Var = kr2Var.B;
            if (l70Var != null && (lq2Var2 = l70Var.f403811d) != null && (linkedList2 = lq2Var2.f404318d) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedList2) {
                    if (((zc5) obj).f415925d == 1) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zc5 zc5Var = (zc5) it.next();
                    xc5 xc5Var = zc5Var.f415926e;
                    if ((xc5Var == null || (p50Var6 = xc5Var.f414207d) == null || (o50Var4 = p50Var6.f407097g) == null || !o50Var4.f406302d) ? false : true) {
                        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
                        xc5 xc5Var2 = zc5Var.f415926e;
                        if (xc5Var2 == null || (p50Var4 = xc5Var2.f414207d) == null || (o50Var3 = p50Var4.f407097g) == null || (str4 = o50Var3.f406303e) == null) {
                            str4 = "";
                        }
                        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str4, true);
                        String strL2 = d3VarN != null ? d3VarN.l2() : null;
                        if (strL2 == null) {
                            strL2 = "";
                        }
                        sb6.append(strL2);
                    } else {
                        if (xc5Var == null || (p50Var5 = xc5Var.f414207d) == null || (str5 = p50Var5.f407094d) == null) {
                            str5 = "";
                        }
                        sb6.append(str5);
                    }
                }
            }
            string = sb6.toString();
        } else {
            StringBuilder sb7 = new StringBuilder();
            l70 l70Var2 = kr2Var.B;
            if (l70Var2 != null && (lq2Var = l70Var2.f403811d) != null && (linkedList = lq2Var.f404318d) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : linkedList) {
                    if (((zc5) obj2).f415925d == 1) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    zc5 zc5Var2 = (zc5) it5.next();
                    xc5 xc5Var3 = zc5Var2.f415926e;
                    if ((xc5Var3 == null || (p50Var3 = xc5Var3.f414208e) == null || (o50Var2 = p50Var3.f407097g) == null || !o50Var2.f406302d) ? false : true) {
                        com.tencent.mm.storage.o3 o3VarFa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
                        xc5 xc5Var4 = zc5Var2.f415926e;
                        if (xc5Var4 == null || (p50Var = xc5Var4.f414208e) == null || (o50Var = p50Var.f407097g) == null || (str2 = o50Var.f406303e) == null) {
                            str2 = "";
                        }
                        com.tencent.mm.storage.d3 d3VarN2 = o3VarFa2.n(str2, true);
                        String strL22 = d3VarN2 != null ? d3VarN2.l2() : null;
                        if (strL22 == null) {
                            strL22 = "";
                        }
                        sb7.append(strL22);
                    } else {
                        if (xc5Var3 == null || (p50Var2 = xc5Var3.f414208e) == null || (str3 = p50Var2.f407094d) == null) {
                            str3 = "";
                        }
                        sb7.append(str3);
                    }
                }
            }
            string = sb7.toString();
        }
        String str6 = string;
        kotlin.jvm.internal.o.d(str6);
        return str6;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00ad A[Catch: Exception -> 0x00cc, TryCatch #0 {Exception -> 0x00cc, blocks: (B:93:0x005f, B:95:0x0067, B:97:0x006f, B:99:0x0090, B:101:0x0096, B:103:0x009a, B:111:0x00a7, B:113:0x00ad, B:114:0x00b1, B:116:0x00b9, B:119:0x00c1, B:121:0x00c7), top: B:127:0x005f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(com.tencent.mm.plugin.finder.extension.reddot.ra r12, wq4.kr2 r13) throws org.json.JSONException {
        /*
            r11 = this;
            wq4.lk2 r0 = r12.field_ctrInfo
            int r0 = r0.f404135e
            java.lang.String r1 = r13.f403377i
            java.lang.String r2 = "FinderEntrance"
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            java.lang.String r3 = ";"
            java.lang.String r4 = ","
            java.lang.String r5 = "has_finderuser_info"
            java.lang.String r6 = "FinderMentionEntrance"
            r7 = 0
            r8 = 2
            r9 = 1
            r10 = 0
            if (r1 != 0) goto L5f
            java.lang.String r1 = r13.f403377i
            boolean r1 = kotlin.jvm.internal.o.b(r1, r6)
            if (r1 == 0) goto L23
            goto L5f
        L23:
            if (r0 == r8) goto L33
            if (r0 == r9) goto L33
            r1 = 1028(0x404, float:1.44E-42)
            if (r0 == r1) goto L33
            r1 = 29
            if (r0 != r1) goto L30
            goto L33
        L30:
            java.lang.String r12 = ""
            return r12
        L33:
            java.lang.String r12 = r12.field_username
            org.json.JSONObject r12 = r11.c(r12)
            int r0 = r13.f403372d
            if (r0 != r8) goto L43
            int r0 = r13.f403373e
            if (r0 <= 0) goto L43
            r0 = r9
            goto L44
        L43:
            r0 = r10
        L44:
            if (r0 == 0) goto L47
            goto L48
        L47:
            r13 = r7
        L48:
            if (r13 == 0) goto L4d
            r12.put(r5, r9)
        L4d:
            r11.d(r12)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "toString(...)"
            kotlin.jvm.internal.o.f(r12, r13)
            java.lang.String r12 = wk5.i0.r(r12, r4, r3, r10)
            return r12
        L5f:
            java.lang.String r12 = r13.f403377i     // Catch: java.lang.Exception -> Lcc
            boolean r12 = kotlin.jvm.internal.o.b(r12, r2)     // Catch: java.lang.Exception -> Lcc
            if (r12 != 0) goto L6f
            java.lang.String r12 = r13.f403377i     // Catch: java.lang.Exception -> Lcc
            boolean r12 = kotlin.jvm.internal.o.b(r12, r6)     // Catch: java.lang.Exception -> Lcc
            if (r12 == 0) goto Ld7
        L6f:
            java.lang.Class<dz0.w6> r12 = dz0.w6.class
            bv4.m r12 = bv4.n0.c(r12)     // Catch: java.lang.Exception -> Lcc
            dz0.w6 r12 = (dz0.w6) r12     // Catch: java.lang.Exception -> Lcc
            pp2.z8 r12 = r12.ke()     // Catch: java.lang.Exception -> Lcc
            k12.b r0 = k12.b.f285577e     // Catch: java.lang.Exception -> Lcc
            java.lang.String r0 = r0.m0()     // Catch: java.lang.Exception -> Lcc
            org.json.JSONObject r0 = r11.c(r0)     // Catch: java.lang.Exception -> Lcc
            r11.d(r0)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r1 = r13.f403377i     // Catch: java.lang.Exception -> Lcc
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)     // Catch: java.lang.Exception -> Lcc
            if (r1 == 0) goto Lb1
            wq4.kr2 r12 = r12.G0(r6)     // Catch: java.lang.Exception -> Lcc
            if (r12 == 0) goto Lad
            int r13 = r12.f403372d     // Catch: java.lang.Exception -> Lcc
            if (r13 != r8) goto La0
            int r13 = r12.f403373e     // Catch: java.lang.Exception -> Lcc
            if (r13 <= 0) goto La0
            r13 = r9
            goto La1
        La0:
            r13 = r10
        La1:
            if (r13 == 0) goto La4
            goto La5
        La4:
            r12 = r7
        La5:
            if (r12 == 0) goto Lad
            org.json.JSONObject r12 = r0.put(r5, r9)     // Catch: java.lang.Exception -> Lcc
            if (r12 != 0) goto Lca
        Lad:
            r0.put(r5, r10)     // Catch: java.lang.Exception -> Lcc
            goto Lca
        Lb1:
            java.lang.String r13 = r13.f403377i     // Catch: java.lang.Exception -> Lcc
            boolean r13 = kotlin.jvm.internal.o.b(r13, r6)     // Catch: java.lang.Exception -> Lcc
            if (r13 == 0) goto Lca
            wq4.kr2 r12 = r12.G0(r2)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r13 = "has_other_info"
            if (r12 == 0) goto Lc7
            org.json.JSONObject r12 = r0.put(r13, r9)     // Catch: java.lang.Exception -> Lcc
            if (r12 != 0) goto Lca
        Lc7:
            r0.put(r13, r10)     // Catch: java.lang.Exception -> Lcc
        Lca:
            r7 = r0
            goto Ld7
        Lcc:
            r12 = move-exception
            java.lang.Object[] r13 = new java.lang.Object[r10]
            java.lang.String r0 = "FinderRedDotReporter"
            java.lang.String r1 = "reportFinderEntranceNumDetail"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r12, r1, r13)
        Ld7:
            java.lang.String r12 = java.lang.String.valueOf(r7)
            java.lang.String r12 = wk5.i0.r(r12, r4, r3, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.q2.b(com.tencent.mm.plugin.finder.extension.reddot.ra, wq4.kr2):java.lang.String");
    }

    public final JSONObject c(String str) throws JSONException {
        kr2 kr2VarB0 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterLike", str);
        int i16 = kr2VarB0 != null ? kr2VarB0.f403373e : 0;
        kr2 kr2VarB02 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterComment", str);
        int i17 = kr2VarB02 != null ? kr2VarB02.f403373e : 0;
        kr2 kr2VarB03 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterFollow", str);
        int i18 = kr2VarB03 != null ? kr2VarB03.f403373e : 0;
        int i19 = i16 + i17 + i18;
        kr2 kr2VarB04 = ((w6) bv4.n0.c(w6.class)).ke().b0("finder_private_msg_entrance", str);
        int i26 = kr2VarB04 != null ? kr2VarB04.f403373e : 0;
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("MemberNotificationCenterLike");
        int i27 = kr2VarG0 != null ? kr2VarG0.f403373e : 0;
        kr2 kr2VarG02 = ((w6) bv4.n0.c(w6.class)).ke().G0("MemberNotificationCenterComment");
        int i28 = kr2VarG02 != null ? kr2VarG02.f403373e : 0;
        kr2 kr2VarG03 = ((w6) bv4.n0.c(w6.class)).ke().G0("MemberNotificationCenterJoin");
        int i29 = kr2VarG03 != null ? kr2VarG03.f403373e : 0;
        int i36 = i27 + i28 + i29;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PrivateMsg", i26);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("unreadFollowCnt", i18);
            jSONObject2.put("unreadCommentCnt", i17);
            jSONObject2.put("unreadLikeCount", i16);
            jSONObject2.put("totalCnt", i19);
            jSONObject.put("FinderMsg", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("memberUnreadLikeCount", i27);
            jSONObject3.put("memberUnreadJoinCount", i29);
            jSONObject3.put("memberUnreadCommentCount", i28);
            jSONObject3.put("totalMembershipMsgCnt", i36);
            jSONObject.put("MembershipMsg", jSONObject3);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderRedDotReporter", e16, "optMessageDetailJson", new Object[0]);
        }
        return jSONObject;
    }

    public final JSONObject d(JSONObject jSONObject) throws JSONException {
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("WxMessageLike");
        int i16 = kr2VarG0 != null ? kr2VarG0.f403373e : 0;
        kr2 kr2VarG02 = ((w6) bv4.n0.c(w6.class)).ke().G0("WxMessageComment");
        int i17 = kr2VarG02 != null ? kr2VarG02.f403373e : 0;
        int i18 = i16 + i17;
        kr2 kr2VarG03 = ((w6) bv4.n0.c(w6.class)).ke().G0("finder_wx_private_msg_entrance");
        int i19 = kr2VarG03 != null ? kr2VarG03.f403373e : 0;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("WXPrivateMsg", i19);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("unreadLikeCnt", i16);
            jSONObject2.put("unreadComment", i17);
            jSONObject2.put("totalCnt", i18);
            jSONObject.put("WXUnreadMsg", jSONObject2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderRedDotReporter", e16, "optWxMessageDetailJson", new Object[0]);
        }
        return jSONObject;
    }

    public final void e(String currUI, ra ctrInfo, kr2 showInfo, int i16, String contextId, int i17, int i18, int i19) throws JSONException {
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        al2 al2Var = new al2();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        al2Var.set(0, strYa);
        al2Var.set(1, contextId);
        al2Var.set(2, "");
        h(this, currUI, ctrInfo, showInfo, i16, al2Var, i17, 0, null, i18, 0, null, i19, null, 5824, null);
    }

    public final void k(ra raVar, kr2 kr2Var, int i16, String str, long j16) {
        FinderRedDotPushDropStruct finderRedDotPushDropStruct = new FinderRedDotPushDropStruct();
        if (raVar != null) {
            finderRedDotPushDropStruct.f54891d = raVar.field_ctrType;
            finderRedDotPushDropStruct.f54892e = finderRedDotPushDropStruct.b("RedDotTipsID", raVar.field_tipsId, true);
            finderRedDotPushDropStruct.f54896i = finderRedDotPushDropStruct.b("objectId", ah0.v.t(raVar.c1().getLong(0)), true);
            finderRedDotPushDropStruct.f54897j = finderRedDotPushDropStruct.b(gl.d4.COL_USERNAME, raVar.c1().getString(3), true);
            String string = raVar.c1().toJSON().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderRedDotPushDropStruct.f54898k = finderRedDotPushDropStruct.b("reportExtInfo", wk5.i0.r(string, ",", ";", false), true);
        }
        if (kr2Var != null) {
            finderRedDotPushDropStruct.f54893f = finderRedDotPushDropStruct.b("RedDotShowInfoPath", kr2Var.f403377i, true);
            finderRedDotPushDropStruct.f54894g = finderRedDotPushDropStruct.b("RedDotShowInfoParentPath", kr2Var.f403378m, true);
            finderRedDotPushDropStruct.f54895h = finderRedDotPushDropStruct.b("RedDotShowInfoType", String.valueOf(kr2Var.f403372d), true);
        }
        finderRedDotPushDropStruct.f54899l = i16;
        if (x8.K0(str)) {
            str = f230566b;
        }
        finderRedDotPushDropStruct.f54900m = finderRedDotPushDropStruct.b("ContextID", str, true);
        finderRedDotPushDropStruct.f54904q = j16;
        finderRedDotPushDropStruct.f54902o = kc.c();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderRedDotPushDropStruct.f54903p = finderRedDotPushDropStruct.b("sessionId", strYa, true);
        finderRedDotPushDropStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderRedDotPushDropStruct);
    }

    public final void n(ra ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoC1 = ctrInfo.c1();
        if (finderTipsShowEntranceExtInfoC1.getLong(0) == 0) {
            return;
        }
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(finderTipsShowEntranceExtInfoC1.getLong(0)));
        ij0 ij0Var = new ij0();
        ij0Var.set(0, finderTipsShowEntranceExtInfoC1.getByteString(6));
        ij0Var.set(1, Integer.valueOf(finderTipsShowEntranceExtInfoC1.getInteger(2)));
        hj0Var.set(6, ij0Var);
        StringBuilder sb6 = new StringBuilder("[reportCurrentEntranceRedDot] objectId=");
        sb6.append(ah0.v.t(hj0Var.getLong(0)));
        sb6.append(" jump_tab_type=");
        sb6.append(finderTipsShowEntranceExtInfoC1.getInteger(2));
        sb6.append(" tab_tips_by_pass_info=");
        sb6.append(finderTipsShowEntranceExtInfoC1.getByteString(6) != null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotReporter", sb6.toString(), null);
        rg0.j1.d().g(new g32.u4((al2) null, 2, hj0Var, (String) null));
    }

    public final void o(int i16, long j16, ra raVar, kr2 kr2Var, String detail) {
        n50 n50Var;
        a46 a46Var;
        String str;
        lk2 lk2Var;
        kotlin.jvm.internal.o.g(detail, "detail");
        DiscoveryTabsRedDotImpClickStruct discoveryTabsRedDotImpClickStruct = new DiscoveryTabsRedDotImpClickStruct();
        discoveryTabsRedDotImpClickStruct.f53111f = i16;
        discoveryTabsRedDotImpClickStruct.f53115j = j16;
        discoveryTabsRedDotImpClickStruct.f53118m = kc.c();
        String str2 = "";
        if (raVar != null) {
            discoveryTabsRedDotImpClickStruct.f53109d = raVar.field_ctrInfo.f404135e;
            String str3 = raVar.field_tips_uuid;
            if (str3 == null) {
                str3 = "";
            }
            discoveryTabsRedDotImpClickStruct.f53124s = discoveryTabsRedDotImpClickStruct.b("RedDotTipsUuid", str3, true);
            nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
            long j17 = raVar.c1().getLong(0);
            ((mz.m) rVar).getClass();
            discoveryTabsRedDotImpClickStruct.f53112g = discoveryTabsRedDotImpClickStruct.b("feedid", fx1.b.s(j17), true);
            discoveryTabsRedDotImpClickStruct.f53113h = discoveryTabsRedDotImpClickStruct.b(gl.d4.COL_USERNAME, raVar.N.getString(14), true);
            discoveryTabsRedDotImpClickStruct.f53116k = discoveryTabsRedDotImpClickStruct.b("RedDotTipsID", raVar.field_tipsId, true);
        }
        if (kr2Var != null) {
            FinderTipsShowDiscoveryExtInfo finderTipsShowDiscoveryExtInfo = new FinderTipsShowDiscoveryExtInfo();
            String str4 = null;
            if (kr2Var.f403379n == 3) {
                com.tencent.mm.protobuf.g gVar = kr2Var.f403380o;
                finderTipsShowDiscoveryExtInfo.parseFrom(gVar != null ? gVar.g() : null);
            }
            String str5 = finderTipsShowDiscoveryExtInfo.show_ext_info;
            if (str5 == null || str5.length() == 0) {
                if (raVar != null && (lk2Var = raVar.field_ctrInfo) != null) {
                    str4 = lk2Var.f404147t;
                }
                str5 = str4;
            }
            discoveryTabsRedDotImpClickStruct.f53110e = discoveryTabsRedDotImpClickStruct.b("showinfopath", "Discovery", true);
            discoveryTabsRedDotImpClickStruct.f53119n = kr2Var.f403376h;
            discoveryTabsRedDotImpClickStruct.f53114i = discoveryTabsRedDotImpClickStruct.b("reportext", str5, true);
            discoveryTabsRedDotImpClickStruct.f53117l = discoveryTabsRedDotImpClickStruct.b("RedDotShowInfoTitle", kr2Var.f403374f, true);
            discoveryTabsRedDotImpClickStruct.f53123r = kr2Var.f403372d;
            qa qaVar = kr2Var.f403389x;
            if (qaVar != null && (n50Var = qaVar.f408150d) != null && (a46Var = n50Var.f405395e) != null && (str = a46Var.f394433d) != null) {
                str2 = str;
            }
            discoveryTabsRedDotImpClickStruct.f53122q = discoveryTabsRedDotImpClickStruct.b("subtitle", str2, true);
            discoveryTabsRedDotImpClickStruct.f53121p = kr2Var.f403373e;
            discoveryTabsRedDotImpClickStruct.f53120o = discoveryTabsRedDotImpClickStruct.b("RedDotCountNumDetail", detail, true);
        }
        discoveryTabsRedDotImpClickStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(discoveryTabsRedDotImpClickStruct);
    }
}
