package com.tencent.mm.plugin.sns.model;

import android.view.Menu;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.autogen.events.TranslateMessageEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ax;
import dl.cx;
import dl.dx;
import dl.ez;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.mv5;

/* loaded from: classes4.dex */
public abstract class s6 {

    /* renamed from: a */
    public static final HashMap f154919a = new HashMap();

    /* renamed from: b */
    public static final LinkedList f154920b = new LinkedList();

    public static void a(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("addTranlsateInfoFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (map.containsKey(str)) {
            r6 r6Var = (r6) map.get(str);
            r6Var.f154891f = i16 | r6Var.f154891f;
            map.put(str, r6Var);
        }
        SnsMethodCalculate.markEndTimeMs("addTranlsateInfoFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void b(Menu menu, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dealAddTransChangeMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (z16) {
            menu.add(0, 34, 0, R.string.ly9);
        } else {
            menu.add(0, 35, 0, R.string.ly9);
        }
        SnsMethodCalculate.markEndTimeMs("dealAddTransChangeMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void c(Menu menu, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dealAddTranslateMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (g()) {
            if (z16) {
                menu.add(0, 14, 0, R.string.jgl);
            } else {
                menu.add(0, 15, 0, R.string.jgl);
            }
        }
        SnsMethodCalculate.markEndTimeMs("dealAddTranslateMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void d(Menu menu, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dealAddUnTranslateMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (g()) {
            if (z16) {
                menu.add(0, 16, 0, R.string.jgn);
            } else {
                menu.add(0, 17, 0, R.string.jgn);
            }
        }
        SnsMethodCalculate.markEndTimeMs("dealAddUnTranslateMenu", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static String e(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("genCommentTranlsateId", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        String str3 = str + ";" + str2;
        SnsMethodCalculate.markEndTimeMs("genCommentTranlsateId", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        return str3;
    }

    public static r6 f(String str) {
        SnsMethodCalculate.markStartTimeMs("getCacheTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("getCacheTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
            return null;
        }
        r6 r6Var = (r6) map.get(str);
        SnsMethodCalculate.markEndTimeMs("getCacheTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        return r6Var;
    }

    public static boolean g() {
        SnsMethodCalculate.markStartTimeMs("isTranslateFeatureOn", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        oq4.l.g("translate");
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("TranslateSnsOff");
        if (x8.K0(strD)) {
            SnsMethodCalculate.markEndTimeMs("isTranslateFeatureOn", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
            return true;
        }
        if (x8.D1(strD, 0) != 0) {
            SnsMethodCalculate.markEndTimeMs("isTranslateFeatureOn", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isTranslateFeatureOn", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        return true;
    }

    public static boolean h(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("isTranslateInfoContainsFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("isTranslateInfoContainsFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
            return false;
        }
        boolean z16 = (((r6) map.get(str)).f154891f & i16) != 0;
        SnsMethodCalculate.markEndTimeMs("isTranslateInfoContainsFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        return z16;
    }

    public static void i(String str, int i16, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("notifyTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (map.containsKey(str)) {
            r6 r6Var = (r6) map.get(str);
            r6Var.f154888c = str3;
            r6Var.f154887b = str2;
            r6Var.f154889d = true;
            r6Var.f154890e = x8.K0(str2);
            r6Var.f154894i = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            map.put(str, r6Var);
        }
        if (x8.K0(str2)) {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.jgm, 1).show();
        }
        SnsTranslateFinishEvent snsTranslateFinishEvent = new SnsTranslateFinishEvent();
        ax axVar = snsTranslateFinishEvent.f52186g;
        axVar.f212348a = i16;
        axVar.f212349b = str;
        axVar.f212350c = str2;
        axVar.f212351d = str3;
        snsTranslateFinishEvent.e();
        SnsMethodCalculate.markEndTimeMs("notifyTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void j(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyTranslateStart", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (!map.containsKey(str)) {
            r6 r6Var = new r6();
            r6Var.f154886a = str;
            r6Var.f154888c = null;
            r6Var.f154887b = null;
            r6Var.f154889d = false;
            r6Var.f154890e = false;
            r6Var.f154893h = true;
            r6Var.f154892g = true;
            map.put(str, r6Var);
        }
        SnsTranslateStartEvent snsTranslateStartEvent = new SnsTranslateStartEvent();
        cx cxVar = snsTranslateStartEvent.f52188g;
        cxVar.f212521a = i16;
        cxVar.f212522b = str;
        snsTranslateStartEvent.e();
        SnsMethodCalculate.markEndTimeMs("notifyTranslateStart", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void k(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("removeTranslateInfoFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map = f154919a;
        if (map.containsKey(str)) {
            r6 r6Var = (r6) map.get(str);
            r6Var.f154891f &= ~i16;
            if (i16 != 2 && i16 == 4) {
                r6Var.f154893h = true;
            }
            map.put(str, r6Var);
        }
        SnsMethodCalculate.markEndTimeMs("removeTranslateInfoFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void l(com.tencent.mm.plugin.sns.ui.u1 u1Var) {
        mv5 mv5Var;
        SnsMethodCalculate.markStartTimeMs("translateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (u1Var != null && (mv5Var = u1Var.f160679e) != null) {
            String str = u1Var.f160677c;
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTranslateManager", "commentContent is empty, quit translate", null);
                SnsMethodCalculate.markEndTimeMs("translateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            int i16 = mv5Var.f405210m;
            sb6.append(i16 != 0 ? i16 : mv5Var.f405215r);
            sb6.append("");
            String strE = e(u1Var.f160676b, sb6.toString());
            HashMap map = f154919a;
            if (map.containsKey(strE)) {
                r6 r6Var = (r6) map.get(strE);
                String strC = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
                if (r6Var.f154889d && !x8.K0(r6Var.f154887b) && strC.equals(r6Var.f154894i)) {
                    i(r6Var.f154886a, 2, r6Var.f154887b, r6Var.f154888c);
                    SnsMethodCalculate.markEndTimeMs("translateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                    return;
                }
                map.remove(strE);
            }
            TranslateMessageEvent translateMessageEvent = new TranslateMessageEvent();
            ez ezVar = translateMessageEvent.f52241g;
            ezVar.f212757c = strE;
            ezVar.f212755a = str;
            ezVar.f212758d = 3;
            ezVar.f212756b = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            translateMessageEvent.e();
            j(strE, 2);
            q6 q6Var = new q6();
            q6Var.f154853a = strE;
            q6Var.f154856d = 3;
            f154920b.add(q6Var);
        }
        SnsMethodCalculate.markEndTimeMs("translateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void m(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("translatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (snsInfo != null) {
            String snsId = snsInfo.getSnsId();
            long j16 = snsInfo.field_snsId;
            HashMap map = f154919a;
            if (j16 == 0) {
                map.remove(snsId);
                i(snsId, 1, null, null);
                SnsMethodCalculate.markEndTimeMs("translatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                return;
            }
            if (map.containsKey(snsId)) {
                r6 r6Var = (r6) map.get(snsId);
                String strC = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
                if (r6Var.f154889d && !r6Var.f154890e && strC.equals(r6Var.f154894i)) {
                    i(r6Var.f154886a, 1, r6Var.f154887b, r6Var.f154888c);
                    SnsMethodCalculate.markEndTimeMs("translatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                    return;
                }
                map.remove(snsId);
            }
            if (snsInfo.getTimeLine() != null) {
                String str = snsInfo.getTimeLine().ContentDesc;
                TranslateMessageEvent translateMessageEvent = new TranslateMessageEvent();
                ez ezVar = translateMessageEvent.f52241g;
                ezVar.f212757c = snsId;
                ezVar.f212755a = str;
                ezVar.f212758d = 2;
                ezVar.f212756b = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
                translateMessageEvent.e();
                j(snsInfo.getSnsId() + "", 1);
                q6 q6Var = new q6();
                q6Var.f154853a = snsId;
                q6Var.f154856d = 2;
                f154920b.add(q6Var);
            }
        }
        SnsMethodCalculate.markEndTimeMs("translatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void n(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("unTranslatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (snsInfo != null) {
            String snsId = snsInfo.getSnsId();
            p(f(snsId));
            SnsUnTranslateEvent snsUnTranslateEvent = new SnsUnTranslateEvent();
            dx dxVar = snsUnTranslateEvent.f52189g;
            dxVar.f212660a = 1;
            dxVar.f212661b = snsId;
            snsUnTranslateEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("unTranslatePost", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void o(r6 r6Var) {
        SnsMethodCalculate.markStartTimeMs("updateAnimFlagWhenTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        int i16 = r6Var.f154891f;
        if ((i16 & 2) != 0) {
            r6Var.f154892g = false;
        } else if ((i16 & 4) != 0) {
            r6Var.f154893h = false;
        }
        f154919a.put(r6Var.f154886a, r6Var);
        SnsMethodCalculate.markEndTimeMs("updateAnimFlagWhenTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }

    public static void p(r6 r6Var) {
        SnsMethodCalculate.markStartTimeMs("updateAnimFlagWhenUnTranslateTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        int i16 = r6Var.f154891f;
        if ((i16 & 2) != 0) {
            r6Var.f154892g = true;
        } else if ((i16 & 4) != 0) {
            r6Var.f154893h = true;
        }
        f154919a.put(r6Var.f154886a, r6Var);
        SnsMethodCalculate.markEndTimeMs("updateAnimFlagWhenUnTranslateTranslateFinish", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
    }
}
