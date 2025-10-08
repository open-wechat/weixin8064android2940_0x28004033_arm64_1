package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import wq4.h96;

/* loaded from: classes9.dex */
public class e {
    public static List b(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            String str = (String) j1.u().d().l(274436, null);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (c(kVar) && (x8.K0(kVar.field_lang) || kVar.field_lang.toLowerCase().contains(k2.d().toLowerCase()))) {
                    if (x8.K0(kVar.field_regCountry) || (!x8.K0(str) && kVar.field_regCountry.toLowerCase().contains(str.toLowerCase()))) {
                        arrayList.add(kVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean c(k kVar) {
        if (kVar == null) {
            return false;
        }
        j jVarA = f.a(kVar.field_tipId);
        int i16 = kVar.field_path;
        if (f.f143541c == null) {
            f.f143541c = new f();
        }
        f.f143541c.getClass();
        s.e.a(((HashMap) f.f143540b).get(Integer.valueOf(i16)));
        m2.e("MicroMsg.NewTips.NewTipsFilterPool", "Invalid pathId:%s", Integer.valueOf(i16));
        if (jVarA != null && x8.K0(lc3.b.f297466a.a())) {
            m2.j("MicroMsg.NewTips.NewTipsIdVoiceInputWetypeFilter", "ifShow no", null);
            return false;
        }
        return true;
    }

    public boolean a(d dVar) {
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsManager", "can not show new  tips\uff01\uff01 tipsInfo is null !!", null);
            return false;
        }
        if (dVar.field_isExit && !dVar.field_hadRead && f(dVar)) {
            return true;
        }
        m2.j("MicroMsg.NewTipsManager", "can not show tips, isExit:%s, hadRead:%s, timeEffective:%s", Boolean.valueOf(dVar.field_isExit), Boolean.valueOf(dVar.field_hadRead), Boolean.valueOf(f(dVar)));
        return false;
    }

    public boolean d(d dVar) {
        h96 h96Var;
        h96 h96Var2;
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsManager", "check path, tipsInfo is null!!!", null);
            return false;
        }
        d dVarX0 = jc3.i.aa().x0(dVar.field_tipId);
        if (dVarX0 != null && (h96Var = dVarX0.field_tipsShowInfo) != null && (h96Var2 = dVar.field_tipsShowInfo) != null) {
            String str = h96Var.f400645g;
            String str2 = h96Var2.f400645g;
            if (str == null && str2 == null) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
            m2.j("MicroMsg.NewTipsManager", "path illegal, localPath:%s, newPath:%s", str, str2);
        }
        return false;
    }

    public boolean e(int i16) {
        String str;
        long j16;
        int i17;
        int i18;
        h96 h96Var;
        d dVarX0 = jc3.i.aa().x0(i16);
        if (dVarX0 == null) {
            m2.e("MicroMsg.NewTipsManager", "showDot, newTipsInfo is null !!", null);
            return false;
        }
        if (a(jc3.i.aa().x0(i16)) && (h96Var = dVarX0.field_tipsShowInfo) != null && h96Var.f400642d == 0) {
            String str2 = String.format("newtips_show_%d-%d", Integer.valueOf(dVarX0.field_tipId), Integer.valueOf(dVarX0.field_tipVersion));
            if (a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getBoolean(str2, false)) {
                return true;
            }
            int i19 = dVarX0.field_tipId;
            int i26 = dVarX0.field_tipVersion;
            int i27 = dVarX0.field_tipType;
            long j17 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_gettipstime", 0L);
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putLong("newtips_realshow_time", jCurrentTimeMillis).commit();
            h96 h96Var2 = dVarX0.field_tipsShowInfo;
            int i28 = h96Var2 != null ? h96Var2.f400642d : 0;
            String str3 = h96Var2 != null ? h96Var2.f400643e : "";
            String str4 = h96Var2 != null ? h96Var2.f400644f : "";
            String str5 = h96Var2 != null ? h96Var2.f400645g : "";
            m2.j("MicroMsg.NewTipsManager", "newtipsreport:%d", 1);
            g0.INSTANCE.c(14995, Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), Long.valueOf(j17), "", "", "", Long.valueOf(jCurrentTimeMillis), "", "", "", Integer.valueOf(i28), str3, str4, str5, "", 1, "");
            a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putBoolean(str2, true).commit();
            return true;
        }
        String str6 = String.format("newtips_dismiss_%d-%d", Integer.valueOf(dVarX0.field_tipId), Integer.valueOf(dVarX0.field_tipVersion));
        if (a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getBoolean(str6, false)) {
            return false;
        }
        int i29 = dVarX0.field_tipId;
        int i36 = dVarX0.field_tipVersion;
        int i37 = dVarX0.field_tipType;
        long j18 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_gettipstime", 0L);
        long j19 = dVarX0.field_beginShowTime;
        long j26 = dVarX0.field_overdueTime;
        long j27 = dVarX0.field_disappearTime;
        long j28 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_realshow_time", 0L);
        long j29 = a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).getLong("newtips_makeread_time", 0L);
        long j36 = j29 - j28;
        long jI1 = x8.i1();
        if (d(dVarX0) && g(dVarX0)) {
            if (dVarX0.field_hadRead) {
                i18 = 4;
                j16 = j26;
            } else {
                j16 = j26;
                long j37 = dVarX0.field_disappearTime;
                if (j37 == 0 || jI1 <= j37) {
                    i17 = i36;
                    long j38 = dVarX0.field_overdueTime;
                    if (j38 != 0) {
                        str = str6;
                        long j39 = dVarX0.field_beginShowTime + j38;
                        if (j39 <= j37 && jI1 > j39) {
                            i18 = 2;
                        }
                    } else {
                        str = str6;
                    }
                    i18 = 0;
                } else {
                    i18 = 3;
                }
            }
            str = str6;
            i17 = i36;
        } else {
            str = str6;
            j16 = j26;
            i17 = i36;
            i18 = 1;
        }
        h96 h96Var3 = dVarX0.field_tipsShowInfo;
        int i38 = h96Var3 != null ? h96Var3.f400642d : 0;
        String str7 = h96Var3 != null ? h96Var3.f400643e : "";
        String str8 = h96Var3 != null ? h96Var3.f400644f : "";
        String str9 = h96Var3 != null ? h96Var3.f400645g : "";
        long j46 = dVarX0.field_pagestaytime;
        m2.j("MicroMsg.NewTipsManager", "newtipsreport:%d", 2);
        g0.INSTANCE.c(14995, Integer.valueOf(i29), Integer.valueOf(i17), Integer.valueOf(i37), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j16), Long.valueOf(j27), Long.valueOf(j28), Long.valueOf(j29), Long.valueOf(j36), Integer.valueOf(i18), Integer.valueOf(i38), str7, str8, str9, "", 2, Long.valueOf(j46));
        if (i37 == 1) {
            nc3.a aVarAa = jc3.i.aa();
            aVarAa.getClass();
            String str10 = "delete from NewTipsInfo where tipId = " + dVarX0.field_tipId;
            m2.j("MicroMsg.NewTipsCompatInfoStorage", "delete sql: " + str10, null);
            aVarAa.f309906d.i("NewTipsInfo", str10);
            aVarAa.doNotify(dVarX0.field_tipId + "", 5, Integer.valueOf(dVarX0.field_tipId));
        }
        a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putBoolean(str, true).commit();
        return false;
    }

    public boolean f(d dVar) {
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsManager", "check time, tipsInfo is null!!!", null);
            return false;
        }
        long jI1 = x8.i1();
        long j16 = dVar.field_overdueTime;
        if (j16 != 0 || dVar.field_disappearTime != 0) {
            Long lValueOf = Long.valueOf(Math.min(dVar.field_beginShowTime + j16, dVar.field_disappearTime));
            z = jI1 >= dVar.field_beginShowTime && jI1 <= lValueOf.longValue();
            if (jI1 > lValueOf.longValue()) {
                a3.f181960a.getSharedPreferences(a3.e() + "_newtips_report", 0).edit().putLong("newtips_makeread_time", System.currentTimeMillis()).commit();
            }
        }
        m2.j("MicroMsg.NewTipsManager", "timeEffective current: %s, overdueTime: %s, disappearTime: %s, show:%s", Long.valueOf(jI1), Long.valueOf(dVar.field_overdueTime), Long.valueOf(dVar.field_disappearTime), Boolean.valueOf(z));
        return z;
    }

    public boolean g(d dVar) {
        if (dVar == null) {
            m2.e("MicroMsg.NewTipsManager", "check version, tipsInfo is null!!!", null);
            return false;
        }
        d dVarX0 = jc3.i.aa().x0(dVar.field_tipId);
        if (dVarX0 != null) {
            int i16 = dVar.field_tipVersion;
            int i17 = dVarX0.field_tipVersion;
            if (i16 > i17) {
                return true;
            }
            if (!dVar.field_hadRead && i16 == i17) {
                return true;
            }
        }
        return false;
    }
}
