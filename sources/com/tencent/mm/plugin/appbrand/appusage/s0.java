package com.tencent.mm.plugin.appbrand.appusage;

import android.util.Pair;
import com.tencent.mm.accessibility.uitl.AccUtil;
import java.util.Iterator;
import wq4.f96;

/* loaded from: classes8.dex */
public abstract class s0 {

    /* renamed from: a */
    public static int f72146a = 0;

    /* renamed from: b */
    public static String f72147b = "";

    /* renamed from: c */
    public static int f72148c = 0;

    /* renamed from: d */
    public static String f72149d = "";

    /* renamed from: e */
    public static long f72150e = 0;

    /* renamed from: f */
    public static boolean f72151f = true;

    public static void a(int i16, int i17, boolean z16) {
        int i18;
        String str;
        String str2;
        if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
            b(i16, 0, "", "", i17, 0);
            return;
        }
        if (z16) {
            b(i16, f72146a, f72147b, f72149d, i17, f72148c);
            return;
        }
        boolean zC = false;
        f72146a = 0;
        f72147b = "";
        f72149d = "";
        f72148c = 0;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        Pair pairC = jc3.i.ga().c(new nc3.c(43));
        Object obj = pairC.second;
        if (obj != null) {
            String str3 = ((f96) obj).f398909v == null ? "" : ((f96) obj).f398909v;
            int i19 = ((f96) obj).f398908u;
            str2 = ((f96) obj).f398895e != null ? ((f96) obj).f398895e : "";
            str = str3;
            i18 = i19;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandEntranceReportLogic", "newTipsInfo.second is null", null);
            i18 = 0;
            str = "";
            str2 = str;
        }
        Object obj2 = pairC.first;
        if (obj2 != null && ((com.tencent.mm.plugin.newtips.model.q) obj2).f143564f != null && ((com.tencent.mm.plugin.newtips.model.q) obj2).f143564f.size() > 0) {
            Iterator it = ((com.tencent.mm.plugin.newtips.model.q) pairC.first).f143564f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.tencent.mm.plugin.newtips.model.k kVar = (com.tencent.mm.plugin.newtips.model.k) it.next();
                if (kVar.field_tipId == i18 && i18 != 0) {
                    ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                    jc3.i.ga().getClass();
                    zC = com.tencent.mm.plugin.newtips.model.e.c(kVar);
                    break;
                }
            }
        }
        if (!zC) {
            b(i16, 0, "", "", i17, 0);
            return;
        }
        f72146a = 1;
        f72147b = str;
        f72149d = str2;
        f72148c = i18;
        b(i16, 1, str, str2, i17, i18);
    }

    public static void b(int i16, int i17, String str, String str2, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "log 28783: actionType:%d, hasRedDot:%d, redDotId:%s, redDotTitle:%s, appType:%d, tipsId:%d", Integer.valueOf(i16), Integer.valueOf(i17), str, str2, Integer.valueOf(i18), Integer.valueOf(i19));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28783, Integer.valueOf(i16), Integer.valueOf(i17), str, str2, Integer.valueOf(i18), Integer.valueOf(i19));
    }
}
