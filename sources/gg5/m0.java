package gg5;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes6.dex */
public abstract class m0 {

    /* renamed from: d */
    public static boolean f247002d;

    /* renamed from: a */
    public String f247003a = p() + "Scheduler";

    /* renamed from: b */
    public boolean f247004b = false;

    /* renamed from: c */
    public o0 f247005c;

    public static boolean D(long j16) {
        return j16 >= 1800000 && j16 < 259200000;
    }

    public static boolean E(double d16, double d17) {
        return d16 >= 0.0d && d16 <= 24.0d && d17 >= 0.0d && d17 <= 24.0d && d17 >= d16;
    }

    public static void R(boolean z16) {
        f247002d = z16;
    }

    public static long l() {
        long jI = com.tencent.xweb.b.m().i("force_cmd_period", "tools", 0) * 60000;
        if (D(jI)) {
            return jI;
        }
        long j16 = y3.f247094a;
        if (D(j16)) {
            return j16;
        }
        com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
        bVarM.getClass();
        int i16 = -1;
        try {
            String strG = bVarM.g("setConfigPeriod", "tools");
            if (strG != null && !strG.isEmpty()) {
                int i17 = Integer.parseInt(strG);
                if (i17 >= 30) {
                    i16 = i17 * 60 * 1000;
                }
            }
        } catch (Throwable th6) {
            w3.d(bVarM.n(), "getCmdFetchConfigPeriodMills, error", th6);
        }
        long j17 = i16;
        if (D(j17)) {
            return j17;
        }
        return 21600000L;
    }

    public static double o(double d16, double d17, double d18) {
        if (d16 > d18 || d18 < d17) {
            w3.c("Scheduler", "getRandomTime, currentHour is bigger than endHour");
            return 0.0d;
        }
        if (d17 >= d16) {
            d16 = d17;
        }
        return d16 + (Math.random() * (d18 - d16));
    }

    public static long r(h hVar, String str) {
        long jRandom;
        int[] iArr;
        long j16;
        double dC;
        int iB;
        boolean zIsEmpty = TextUtils.isEmpty(hVar.f246932h);
        int i16 = 10000;
        k kVar = hVar.f246927c;
        if (zIsEmpty) {
            int i17 = hVar.f246935k;
            if (i17 <= 0) {
                w3.a(str, "no schedule time, return 100");
                return 100L;
            }
            if (0 == i17 * 60 * 1000) {
                w3.g(str, "getUpdateTimeFromPeriod, invalid period");
                jRandom = 0;
            } else {
                int i18 = kVar.f246977o;
                int i19 = (i18 <= 0 || i18 > 10000) ? 0 : i18;
                int i26 = kVar.f246978p;
                if (i26 > 0 && i26 <= 10000) {
                    i16 = i26;
                }
                int i27 = (i16 - i19) + 1;
                if (i27 <= 0) {
                    i27 = 1;
                }
                double d16 = i27;
                double dB = ((u3.b() - i19) * r0) / d16;
                jRandom = (long) (dB + (Math.random() * (((r0 * ((u3.b() + 1) - i19)) / d16) - dB)));
            }
            w3.a(str, "has period, schedule after " + ((jRandom / 60) / 1000) + " minutes to update");
            return System.currentTimeMillis() + jRandom;
        }
        if (TextUtils.isEmpty(hVar.f246932h)) {
            iArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit = hVar.f246932h.split(":");
            int length = strArrSplit.length;
            int i28 = 0;
            while (true) {
                if (i28 < length) {
                    String str2 = strArrSplit[i28];
                    if (!TextUtils.isEmpty(str2)) {
                        a0 a0VarE = b0.e(str2);
                        if (!a0VarE.f246893a) {
                            w3.c("ConfigDef", " parse schedule failed, schedule str is " + hVar.f246932h);
                            break;
                        }
                        iB = a0VarE.b();
                        if (iB < 0 || iB > 10000) {
                            break;
                        }
                        arrayList.add(a0VarE);
                    }
                    i28++;
                } else {
                    if (arrayList.size() == 0) {
                        break;
                    }
                    iArr = new int[arrayList.size()];
                    for (int i29 = 0; i29 < arrayList.size(); i29++) {
                        int iB2 = ((a0) arrayList.get(i29)).b();
                        if (i29 <= 0 || iB2 >= iArr[i29 - 1]) {
                            iArr[i29] = iB2;
                        } else {
                            w3.c("ConfigDef", " get invalid schedule this value smaller than previous one, schedule str is " + hVar.f246932h);
                        }
                    }
                }
            }
            w3.c("ConfigDef", " get invalid schedule value = " + iB + ", schedule str is " + hVar.f246932h);
            iArr = null;
        }
        if (iArr == null || iArr.length == 0) {
            w3.f(str, "getUpdateTimeFromSchedules, invalid schedules");
            j16 = 0;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
            Date date = new Date();
            try {
                if (!TextUtils.isEmpty(hVar.f246933i)) {
                    date = simpleDateFormat.parse(hVar.f246933i);
                }
            } catch (Throwable th6) {
                w3.d(str, "getUpdateTimeFromSchedules error", th6);
                t0.e(903L, 158L, 1L);
            }
            double time = (new Date().getTime() - date.getTime()) / 8.64E7d;
            int i36 = (int) time;
            if (time < 0.0d) {
                i36--;
            }
            if (Math.abs(time) > 365.0d) {
                i36 = 0;
            }
            int i37 = kVar.f246977o;
            if (i37 <= 0 || i37 > 10000) {
                i37 = 0;
            }
            int i38 = kVar.f246978p;
            if (i38 > 0 && i38 <= 10000) {
                i16 = i38;
            }
            double dB2 = ((u3.b() - i37) * 10000.0d) / ((i16 - i37) + 1);
            int i39 = 0;
            while (i39 < iArr.length && dB2 > iArr[i39]) {
                i39++;
            }
            double dA = b0.a();
            double dT = t(hVar.f246930f);
            double dS = s(hVar.f246930f, hVar.f246931g);
            int i46 = i39 - i36;
            w3.f(str, "getUpdateTimeFromSchedules, releaseDate:" + hVar.f246933i + ", currentGrayValue:" + dB2 + ", dayToUpdate:" + i46);
            if (i46 > 0) {
                double dO = o(0.0d, dT, dS);
                w3.f(str, "getUpdateTimeFromSchedules, schedule hour:" + dO);
                dC = (dO * 3600000.0d) + ((double) (((long) (i46 - 1)) * 86400000)) + ((double) b0.c());
                j16 = (long) dC;
            } else {
                if (hVar.f246940p && dA > dT) {
                    w3.f(str, "low priority version, schedule to next day to update");
                } else if (dA >= dS) {
                    w3.f(str, "end hour passed, schedule to next day to update");
                } else {
                    double dO2 = o(dA, dT, dS);
                    w3.f(str, "update today, schedule hour:" + dO2);
                    dC = (dO2 - dA) * 3600000.0d;
                    j16 = (long) dC;
                }
                i46 = 1;
                double dO3 = o(0.0d, dT, dS);
                w3.f(str, "getUpdateTimeFromSchedules, schedule hour:" + dO3);
                dC = (dO3 * 3600000.0d) + ((double) (((long) (i46 - 1)) * 86400000)) + ((double) b0.c());
                j16 = (long) dC;
            }
        }
        w3.a(str, "has scheduler, schedule after " + ((j16 / 60) / 1000) + " minutes to update");
        return System.currentTimeMillis() + j16;
    }

    public static double s(double d16, double d17) {
        if (d17 >= d16 && d17 >= 0.0d && d17 <= 32.0d) {
            return d17;
        }
        return 24.0d;
    }

    public static double t(double d16) {
        if (d16 < 0.0d || d16 > 24.0d) {
            return 0.0d;
        }
        return d16;
    }

    public boolean A(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return str == null ? str == str2 : str.equals(str2);
    }

    public synchronized boolean B(boolean z16) {
        return C(z16, 0);
    }

    public synchronized boolean C(boolean z16, int i16) {
        long j16;
        boolean z17;
        if (i16 > 2) {
            w3.a(this.f247003a, "isTimeToUpdate, abort because depth > 2");
            return false;
        }
        if (!u()) {
            w3.a(this.f247003a, "isTimeToUpdate, abort because no scheduler");
            return false;
        }
        if (!I() && !f247002d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            double dH = h();
            if (this.f247004b) {
                w3.a(this.f247003a, "isTimeToUpdate, parse update speed failed");
                t0.e(903L, n() + 163, 1L);
            }
            double dG = g();
            if (this.f247004b) {
                w3.a(this.f247003a, "isTimeToUpdate, parse update forward speed failed");
                t0.e(903L, n() + 163, 1L);
            }
            long j17 = i().f247036c;
            if (j17 > 1000) {
                j16 = j17;
                z17 = true;
            } else {
                if (!z16) {
                    return true;
                }
                long jRandom = jCurrentTimeMillis - ((long) (Math.random() * 3600000.0d));
                w3.a(this.f247003a, "no scheduled time, just random a time in one hour");
                t0.e(903L, n() + 155, 1L);
                j16 = jRandom;
                z17 = false;
            }
            w3.a(this.f247003a, "scheduled time is after " + ((j16 - jCurrentTimeMillis) / 60000) + " minutes later");
            long j18 = jCurrentTimeMillis - j16;
            long jC = b0.c();
            long j19 = jC + jCurrentTimeMillis;
            boolean z18 = j16 - 180000 < j19 - 86400000;
            boolean z19 = j16 + 180000 > j19;
            boolean z26 = jC < 180000 || jC + 180000 > 86400000;
            if (!z17) {
                w3.f(this.f247003a, "no scheduled time, ignore dangers time");
            } else {
                if (z18) {
                    w3.a(this.f247003a, "isPastDaySchedule need reschedule to next day");
                    M();
                    t0.e(903L, 146L, 1L);
                    return C(false, i16 + 1);
                }
                if (z19) {
                    w3.a(this.f247003a, "isFutureDaySchedule no need download now");
                    t0.e(903L, 147L, 1L);
                    return false;
                }
                if (z26) {
                    w3.a(this.f247003a, "dangerous time do not update");
                    t0.e(903L, 148L, 1L);
                    return false;
                }
            }
            long j26 = j16;
            if (q(dH, dG, j18)) {
                w3.a(this.f247003a, "time to update");
                t0.e(903L, n() + 152, 1L);
                return true;
            }
            if (x()) {
                w3.a(this.f247003a, "time to update because in free update time zone");
                t0.e(903L, n() + ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, 1L);
                return true;
            }
            if (y(j26, dH / 1.8E7d)) {
                t0.e(903L, n() + 162, 1L);
                return true;
            }
            if (!z17 || Math.abs(jCurrentTimeMillis - i().f247036c) <= 7776000000L) {
                w3.a(this.f247003a, "has scheduler waiting for update, but time is not up");
            } else {
                w3.a(this.f247003a, "has scheduler waiting for update, but time has passed");
                M();
                t0.e(903L, n() + 156, 1L);
            }
            return false;
        }
        w3.a(this.f247003a, "isTimeToUpdate, force update");
        t0.e(903L, n() + 157, 1L);
        return true;
    }

    public void F(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        n0 n0Var = o0Var.f247046m;
        o0Var.f247040g = n0Var.f247015i;
        o0Var.f247039f = n0Var.f247018l;
        o0Var.f247042i = n0Var.f247022p;
        o0Var.f247041h = n0Var.f247020n;
        o0Var.f247043j = false;
        o0Var.f247044k = ig5.a.SEVEN_ZIP;
    }

    public void G(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        n0 n0Var = o0Var.f247046m;
        o0Var.f247040g = n0Var.f247014h;
        o0Var.f247039f = n0Var.f247017k;
        o0Var.f247042i = n0Var.f247022p;
        o0Var.f247041h = n0Var.f247020n;
        o0Var.f247043j = false;
        o0Var.f247044k = ig5.a.ZIP;
    }

    public void H(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        n0 n0Var = o0Var.f247046m;
        o0Var.f247040g = n0Var.f247013g;
        o0Var.f247039f = n0Var.f247016j;
        o0Var.f247042i = n0Var.f247021o;
        o0Var.f247041h = n0Var.f247019m;
        o0Var.f247043j = true;
        o0Var.f247044k = ig5.a.NONE;
    }

    public boolean I() {
        return false;
    }

    public void J() {
        i().f247034a = System.currentTimeMillis();
        i().f247035b = a.b();
        SharedPreferences.Editor editorEdit = x3.b(p()).edit();
        editorEdit.putLong("nLastFetchConfigTime", i().f247034a);
        editorEdit.putString("strLastFetchAbi", i().f247035b);
        editorEdit.commit();
    }

    public void K(int i16) {
        if (i16 == -10) {
            SharedPreferences sharedPreferencesB = x3.b(p());
            int i17 = sharedPreferencesB.getInt("nTryUseSharedCoreCount", 0);
            w3.a(this.f247003a, "onUpdateFailed, shared mode, current nTryUseSharedCoreCount:" + i17);
            int i18 = i17 + 1;
            i().f247038e = i18;
            SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
            editorEdit.putInt("nTryUseSharedCoreCount", i18);
            P(editorEdit, i18);
            editorEdit.commit();
            return;
        }
        if (!z.b()) {
            w3.g(this.f247003a, "onUpdateFailed, network not available");
            return;
        }
        SharedPreferences sharedPreferencesB2 = x3.b(p());
        int i19 = sharedPreferencesB2.getInt("nTryCnt", 0) + 1;
        if (i16 == -3 || i16 == -4) {
            if (!(ig5.c.f270012a != null) || TextUtils.isEmpty(i().f247046m.f247015i)) {
                G(i());
            } else {
                F(i());
            }
            Q(i());
            w3.a(this.f247003a, "onUpdateFailed, do patch failed, switch to " + i().f247044k.name() + " full package update");
        } else if ((i16 == -5 || i16 == -13) && !i().f247043j && ig5.a.SEVEN_ZIP == i().f247044k) {
            G(i());
            Q(i());
            w3.a(this.f247003a, "onUpdateFailed, 7zip full package update failed, switch to zip full package update");
        } else if (i16 <= -2 && i16 >= -5) {
            i19 = (int) (i19 + 5);
        }
        if (i19 > 5) {
            w3.a(this.f247003a, "onUpdateFailed, failed too many times, abandon current scheduler");
            a();
            return;
        }
        i().f247037d = i19;
        SharedPreferences.Editor editorEdit2 = sharedPreferencesB2.edit();
        editorEdit2.putInt("nTryCnt", i19);
        P(editorEdit2, i19);
        editorEdit2.commit();
    }

    public o0 L(o0 o0Var) {
        boolean z16;
        o0 o0VarI = i();
        if (o0Var == null) {
            w3.a(this.f247003a, "onUpdateScheduleConfig, got no schedule need download");
            if (u()) {
                if (o0VarI != null) {
                    w3.a(this.f247003a, "onUpdateScheduleConfig, clear current scheduler, version:" + o0VarI.f247046m.f247011e);
                }
                Q(null);
            }
            return null;
        }
        boolean z17 = z(o0Var, o0VarI);
        n0 n0Var = o0Var.f247046m;
        if (!z17) {
            if (u()) {
                t0.e(903L, 149L, 1L);
                w3.a(this.f247003a, "onUpdateScheduleConfig, got newer scheduler, version: " + n0Var.f247011e);
            }
            Q(o0Var);
            return o0Var;
        }
        boolean zA = A(n0Var.f247008b, o0VarI.f247046m.f247008b);
        boolean z18 = true;
        n0 n0Var2 = o0VarI.f247046m;
        if (zA) {
            z16 = false;
        } else {
            w3.a(this.f247003a, "onUpdateScheduleConfig, update UPDATE_SPEED_CONFIG");
            n0Var2.f247008b = n0Var.f247008b;
            z16 = true;
        }
        if (!A(n0Var.f247009c, n0Var2.f247009c)) {
            w3.a(this.f247003a, "onUpdateScheduleConfig, update UPDATE_FORWARD_SPEED_CONFIG");
            n0Var2.f247009c = n0Var.f247009c;
            z16 = true;
        }
        if (A(n0Var.f247010d, n0Var2.f247010d)) {
            z18 = z16;
        } else {
            w3.a(this.f247003a, "onUpdateScheduleConfig, update UPDATE_SCHEDULE_TIME_RANGE_BIND");
            n0Var2.f247010d = n0Var.f247010d;
        }
        if (z18) {
            Q(o0VarI);
        }
        w3.a(this.f247003a, "onUpdateScheduleConfig, got same scheduler, use current version");
        return o0VarI;
    }

    public void M() {
        long jC;
        double dA = b0.a();
        if (dA < i().f247046m.f247026t || dA < 6.0d) {
            w3.a(this.f247003a, "rescheduleToNextDay, currentHour:" + dA + ", so still schedule in today");
            jC = -((long) (dA * 3600000.0d));
        } else {
            jC = b0.c();
        }
        long jO = (long) (jC + (o(0.0d, t(i().f247046m.f247026t), s(i().f247046m.f247026t, i().f247046m.f247027u)) * 3600000.0d));
        i().f247036c = System.currentTimeMillis() + jO;
        Q(i());
        w3.a(this.f247003a, "rescheduleToNextDay, " + (jO / 60000) + " minutes later");
    }

    public synchronized void N() {
        SharedPreferences.Editor editorEdit = x3.b(p()).edit();
        editorEdit.putLong("nLastFetchConfigTime", 0L);
        editorEdit.commit();
        i().f247034a = 0L;
    }

    public synchronized void O() {
        SharedPreferences.Editor editorEdit = x3.b(p()).edit();
        editorEdit.putLong("nLastFetchConfigTime", 0L);
        editorEdit.commit();
        i().f247034a = 0L;
        i().f247036c = 0L;
    }

    public final synchronized void P(SharedPreferences.Editor editor, int i16) {
        long j16 = i16 * 7200000;
        editor.putLong("nTimeToUpdate", System.currentTimeMillis() + j16);
        w3.a(this.f247003a, "resetNextUpdateTime, update after " + (j16 / 60000) + " minutes");
    }

    public synchronized void Q(o0 o0Var) {
        this.f247005c = o0Var;
        if (o0Var == null) {
            this.f247005c = new o0();
        }
        o0 o0Var2 = this.f247005c;
        p();
        o0Var2.getClass();
        SharedPreferences.Editor editorEdit = x3.b(p()).edit();
        editorEdit.putString("strConfigVer", this.f247005c.f247046m.f247007a);
        editorEdit.putString("UPDATE_SPEED_CONFIG", this.f247005c.f247046m.f247008b);
        editorEdit.putString("UPDATE_FORWARD_SPEED_CONFIG", this.f247005c.f247046m.f247009c);
        editorEdit.putString("UPDATE_SCHEDULE_TIME_RANGE_BIND", this.f247005c.f247046m.f247010d);
        editorEdit.putInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.f247005c.f247046m.f247011e);
        editorEdit.putString("strVersionDetail", this.f247005c.f247046m.f247012f);
        editorEdit.putString("strPatchUrl", this.f247005c.f247046m.f247013g);
        editorEdit.putString("strFullZipPackageUrl", this.f247005c.f247046m.f247014h);
        editorEdit.putString("strFullSevenZipPackageUrl", this.f247005c.f247046m.f247015i);
        editorEdit.putString("patchMd5", this.f247005c.f247046m.f247016j);
        editorEdit.putString("strFullZipPackageMd5", this.f247005c.f247046m.f247017k);
        editorEdit.putString("strFullSevenZipPackageMd5", this.f247005c.f247046m.f247018l);
        editorEdit.putBoolean("bPatchUseCdn", this.f247005c.f247046m.f247019m);
        editorEdit.putBoolean("bFullPackageUseCdn", this.f247005c.f247046m.f247020n);
        editorEdit.putBoolean("bCanPatchUseCellular", this.f247005c.f247046m.f247021o);
        editorEdit.putBoolean("bCanFullPackageUseCellular", this.f247005c.f247046m.f247022p);
        editorEdit.putBoolean("bTryUseSharedCore", this.f247005c.f247046m.f247023q);
        editorEdit.putString("strAbi", this.f247005c.f247046m.f247024r);
        editorEdit.putInt("versionId", this.f247005c.f247046m.f247025s);
        editorEdit.putFloat("timeHourStart", this.f247005c.f247046m.f247026t);
        editorEdit.putFloat("timeHourEnd", this.f247005c.f247046m.f247027u);
        editorEdit.putInt("nPatchType", this.f247005c.f247046m.f247028v);
        editorEdit.putString(ConstantsKinda.INTENT_LITEAPP_PATH, this.f247005c.f247046m.f247029w);
        editorEdit.putInt("nPatchTargetVersion", this.f247005c.f247046m.f247030x);
        editorEdit.putString("strMd5", this.f247005c.f247039f);
        editorEdit.putString("strUrl", this.f247005c.f247040g);
        editorEdit.putBoolean("bIsPatchUpdate", this.f247005c.f247043j);
        editorEdit.putBoolean("bCanUseCellular", this.f247005c.f247042i);
        editorEdit.putBoolean("bUseCdn", this.f247005c.f247041h);
        editorEdit.putLong("nTimeToUpdate", this.f247005c.f247036c);
        editorEdit.putInt("nTryCnt", this.f247005c.f247037d);
        editorEdit.putInt("nTryUseSharedCoreCount", this.f247005c.f247038e);
        editorEdit.putBoolean("skipSubFileMD5Check", this.f247005c.f247045l);
        editorEdit.putString("fullPackageType", this.f247005c.f247044k.name());
        editorEdit.commit();
    }

    public void a() {
        w3.a(this.f247003a, "abandon current scheduler");
        Q(null);
    }

    public synchronized boolean b() {
        boolean z16;
        boolean z17;
        try {
            if (!a.b().equalsIgnoreCase(i().f247035b) && !TextUtils.isEmpty(i().f247035b) && !"true".equalsIgnoreCase(com.tencent.xweb.c.z().g("disable_abi_switch_reset_config_time", "tools"))) {
                w3.a(this.f247003a, "checkNeedFetchConfig, disable_abi_switch_reset_config_time is true");
                return true;
            }
        } catch (Throwable th6) {
            w3.d(this.f247003a, "checkNeedFetchConfig, identify abi switch error", th6);
        }
        if (w()) {
            w3.a(this.f247003a, "checkNeedFetchConfig, in FreeFetchConfigTimeZone");
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = i().f247034a;
        long jL = l();
        if (jCurrentTimeMillis > j16 + jL || jL + jCurrentTimeMillis < j16) {
            z16 = true;
        } else {
            w3.a(this.f247003a, "checkNeedFetchConfig, no need");
            z16 = false;
        }
        if (z16) {
            long j17 = x3.b(p()).getLong("nLastFetchConfigTime", 0L);
            i().f247034a = j17;
            long jL2 = l();
            if (jCurrentTimeMillis > j17 + jL2 || jCurrentTimeMillis + jL2 < j17) {
                z17 = true;
            } else {
                w3.a(this.f247003a, "checkNeedFetchConfig, no need");
                z17 = false;
            }
            if (z17) {
                w3.a(this.f247003a, "checkNeedFetchConfig, need fetch config");
                return true;
            }
        }
        return false;
    }

    public String c() {
        String str;
        String str2;
        if (!u()) {
            return this.f247003a + ": has no scheduler";
        }
        Date date = new Date(i().f247036c);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f247003a);
        sb6.append(": has scheduler for ver = ");
        sb6.append(i().f247046m.f247011e);
        sb6.append(" version id = ");
        sb6.append(i().f247046m.f247025s);
        sb6.append(" update time in ");
        sb6.append(date);
        String str3 = "";
        if (TextUtils.isEmpty(i().f247046m.f247008b)) {
            str = "";
        } else {
            str = " update speed config:" + i().f247046m.f247008b;
        }
        sb6.append(str);
        if (TextUtils.isEmpty(i().f247046m.f247009c)) {
            str2 = "";
        } else {
            str2 = " update forward speed config:" + i().f247046m.f247009c;
        }
        sb6.append(str2);
        if (!TextUtils.isEmpty(i().f247046m.f247010d)) {
            str3 = " update time range config:" + i().f247046m.f247010d;
        }
        sb6.append(str3);
        return sb6.toString();
    }

    public double d(String str) {
        return e(str, b0.a());
    }

    public double e(String str, double d16) {
        p0 p0VarB;
        if (TextUtils.isEmpty(str)) {
            return 1.0d;
        }
        String[] strArrSplit = TextUtils.isEmpty(str) ? null : str.split(";");
        if (strArrSplit == null || strArrSplit.length == 0) {
            this.f247004b = true;
            return 1.0d;
        }
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str2) && (p0VarB = p0.b(str2)) != null && d16 >= p0VarB.f247051a && d16 <= p0VarB.f247052b) {
                return p0VarB.a(d16);
            }
        }
        return 1.0d;
    }

    public final String f(boolean z16) {
        return (!z16 || TextUtils.isEmpty(i().f247046m.f247009c)) ? (z16 || TextUtils.isEmpty(i().f247046m.f247008b)) ? j(z16) : i().f247046m.f247008b : i().f247046m.f247009c;
    }

    public double g() {
        this.f247004b = false;
        return d(f(true)) * 3600000.0d;
    }

    public double h() {
        this.f247004b = false;
        return d(f(false)) * 3600000.0d;
    }

    public synchronized o0 i() {
        o0 o0Var = this.f247005c;
        if (o0Var != null) {
            return o0Var;
        }
        this.f247005c = new o0();
        p();
        SharedPreferences sharedPreferencesB = x3.b(p());
        this.f247005c.f247034a = sharedPreferencesB.getLong("nLastFetchConfigTime", 0L);
        this.f247005c.f247035b = sharedPreferencesB.getString("strLastFetchAbi", "");
        if (!sharedPreferencesB.contains("strUrl")) {
            return this.f247005c;
        }
        this.f247005c.f247046m.f247007a = sharedPreferencesB.getString("strConfigVer", "");
        this.f247005c.f247046m.f247008b = sharedPreferencesB.getString("UPDATE_SPEED_CONFIG", "");
        this.f247005c.f247046m.f247009c = sharedPreferencesB.getString("UPDATE_FORWARD_SPEED_CONFIG", "");
        this.f247005c.f247046m.f247010d = sharedPreferencesB.getString("UPDATE_SCHEDULE_TIME_RANGE_BIND", "");
        this.f247005c.f247046m.f247011e = sharedPreferencesB.getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
        this.f247005c.f247046m.f247012f = sharedPreferencesB.getString("strVersionDetail", "");
        this.f247005c.f247046m.f247013g = sharedPreferencesB.getString("strPatchUrl", "");
        this.f247005c.f247046m.f247014h = sharedPreferencesB.getString("strFullZipPackageUrl", "");
        this.f247005c.f247046m.f247015i = sharedPreferencesB.getString("strFullSevenZipPackageUrl", "");
        this.f247005c.f247046m.f247016j = sharedPreferencesB.getString("patchMd5", "");
        this.f247005c.f247046m.f247017k = sharedPreferencesB.getString("strFullZipPackageMd5", "");
        this.f247005c.f247046m.f247018l = sharedPreferencesB.getString("strFullSevenZipPackageMd5", "");
        this.f247005c.f247046m.f247019m = sharedPreferencesB.getBoolean("bPatchUseCdn", false);
        this.f247005c.f247046m.f247020n = sharedPreferencesB.getBoolean("bFullPackageUseCdn", false);
        this.f247005c.f247046m.f247021o = sharedPreferencesB.getBoolean("bCanPatchUseCellular", false);
        this.f247005c.f247046m.f247022p = sharedPreferencesB.getBoolean("bCanFullPackageUseCellular", false);
        this.f247005c.f247046m.f247023q = sharedPreferencesB.getBoolean("bTryUseSharedCore", true);
        this.f247005c.f247046m.f247024r = sharedPreferencesB.getString("strAbi", "");
        this.f247005c.f247046m.f247025s = sharedPreferencesB.getInt("versionId", 0);
        this.f247005c.f247046m.f247026t = sharedPreferencesB.getFloat("timeHourStart", -1.0f);
        this.f247005c.f247046m.f247027u = sharedPreferencesB.getFloat("timeHourEnd", -1.0f);
        this.f247005c.f247046m.f247028v = sharedPreferencesB.getInt("nPatchType", 1);
        this.f247005c.f247046m.f247029w = sharedPreferencesB.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        this.f247005c.f247046m.f247030x = sharedPreferencesB.getInt("nPatchTargetVersion", 0);
        this.f247005c.f247039f = sharedPreferencesB.getString("strMd5", "");
        this.f247005c.f247040g = sharedPreferencesB.getString("strUrl", "");
        this.f247005c.f247043j = sharedPreferencesB.getBoolean("bIsPatchUpdate", false);
        this.f247005c.f247036c = sharedPreferencesB.getLong("nTimeToUpdate", 0L);
        this.f247005c.f247037d = sharedPreferencesB.getInt("nTryCnt", 0);
        this.f247005c.f247038e = sharedPreferencesB.getInt("nTryUseSharedCoreCount", 0);
        this.f247005c.f247042i = sharedPreferencesB.getBoolean("bCanUseCellular", false);
        this.f247005c.f247041h = sharedPreferencesB.getBoolean("bUseCdn", false);
        this.f247005c.f247045l = sharedPreferencesB.getBoolean("skipSubFileMD5Check", true);
        this.f247005c.f247044k = ig5.a.valueOf(sharedPreferencesB.getString("fullPackageType", "NONE"));
        return this.f247005c;
    }

    public abstract String j(boolean z16);

    public String k() {
        return com.tencent.xweb.b.m().g("UPDATE_SCHEDULE_TIME_RANGE_BIND", "tools");
    }

    public String m() {
        return com.tencent.xweb.b.m().g("FREE_FETCH_CONFIG_TIME_ZONE", "tools");
    }

    public int n() {
        return 0;
    }

    public abstract String p();

    public final boolean q(double d16, double d17, long j16) {
        boolean z16;
        boolean z17 = true;
        boolean z18 = false;
        if (j16 < 0 || j16 > 3600000) {
            z16 = false;
        } else {
            t0.e(903L, n() + 154, 1L);
            z16 = true;
        }
        if (j16 >= 0 && j16 < d16) {
            z18 = true;
        }
        if (j16 >= 0 || (-j16) >= d17) {
            z17 = z18;
        } else {
            t0.e(903L, n() + 161, 1L);
        }
        if (z16 && !z17) {
            t0.e(903L, n() + 150, 1L);
        }
        if (!z16 && z17) {
            t0.e(903L, n() + 151, 1L);
        }
        w3.a(this.f247003a, "shouldUpdateDefault = " + z16 + ", shouldUpdateFromConfig = " + z17);
        return z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean u() {
        /*
            r1 = this;
            monitor-enter(r1)
            gg5.o0 r0 = r1.i()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L1f
            gg5.o0 r0 = r1.i()     // Catch: java.lang.Throwable -> L22
            gg5.n0 r0 = r0.f247046m     // Catch: java.lang.Throwable -> L22
            int r0 = r0.f247011e     // Catch: java.lang.Throwable -> L22
            if (r0 <= 0) goto L1f
            gg5.o0 r0 = r1.i()     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = r0.f247040g     // Catch: java.lang.Throwable -> L22
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r1)
            return r0
        L22:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.m0.u():boolean");
    }

    public void v(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        n0 n0Var = o0Var.f247046m;
        if (!TextUtils.isEmpty(n0Var.f247013g)) {
            H(o0Var);
            return;
        }
        if (!TextUtils.isEmpty(n0Var.f247015i)) {
            if (ig5.c.f270012a != null) {
                F(o0Var);
                return;
            }
        }
        G(o0Var);
    }

    public boolean w() {
        p0 p0VarB;
        String strM = m();
        String[] strArrSplit = TextUtils.isEmpty(strM) ? null : strM.split(";");
        if (strArrSplit != null && strArrSplit.length != 0) {
            double dA = b0.a();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str) && (p0VarB = p0.b(str)) != null && dA >= p0VarB.f247051a && dA <= p0VarB.f247052b) {
                    return ((double) u3.c()) < p0VarB.f247053c * 10000.0d;
                }
            }
        }
        return false;
    }

    public boolean x() {
        String[] strArrSplit;
        String strG = com.tencent.xweb.b.m().g("free_update_time_zone", "tools");
        if (TextUtils.isEmpty(strG) || !strG.contains("-") || (strArrSplit = strG.split("-")) == null || strArrSplit.length != 2) {
            return false;
        }
        a0 a0VarD = b0.d(strArrSplit[0]);
        if (!a0VarD.f246893a) {
            return false;
        }
        a0 a0VarD2 = b0.d(strArrSplit[1]);
        if (!a0VarD2.f246893a || !E(a0VarD.a(), a0VarD2.a())) {
            return false;
        }
        double dA = b0.a();
        return dA >= a0VarD.a() && dA <= a0VarD2.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(long r18, double r20) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.m0.y(long, double):boolean");
    }

    public boolean z(o0 o0Var, o0 o0Var2) {
        n0 n0Var = o0Var.f247046m;
        int i16 = n0Var.f247011e;
        n0 n0Var2 = o0Var2.f247046m;
        if (i16 == n0Var2.f247011e && n0Var.f247025s == n0Var2.f247025s && n0Var.f247022p == n0Var2.f247022p && n0Var.f247020n == n0Var2.f247020n && A(n0Var.f247024r, n0Var2.f247024r)) {
            n0 n0Var3 = o0Var.f247046m;
            String str = n0Var3.f247014h;
            n0 n0Var4 = o0Var2.f247046m;
            if (A(str, n0Var4.f247014h) && A(n0Var3.f247017k, n0Var4.f247017k) && A(n0Var3.f247015i, n0Var4.f247015i) && A(n0Var3.f247018l, n0Var4.f247018l) && n0Var3.f247021o == n0Var4.f247021o && n0Var3.f247019m == n0Var4.f247019m && A(n0Var3.f247013g, n0Var4.f247013g) && A(n0Var3.f247016j, n0Var4.f247016j) && n0Var3.f247028v == n0Var4.f247028v) {
                return true;
            }
        }
        return false;
    }
}
