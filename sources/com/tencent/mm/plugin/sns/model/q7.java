package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;

/* loaded from: classes4.dex */
public final class q7 {

    /* renamed from: a, reason: collision with root package name */
    public static final q7 f154857a = new q7();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.r4 f154858b;

    /* renamed from: c, reason: collision with root package name */
    public static int f154859c;

    /* renamed from: d, reason: collision with root package name */
    public static long f154860d;

    /* renamed from: e, reason: collision with root package name */
    public static long f154861e;

    /* renamed from: f, reason: collision with root package name */
    public static final CopyOnWriteArrayList f154862f;

    static {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("SnsWsFoldManager");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        f154858b = r4VarH;
        f154859c = 2;
        f154860d = 604800000L;
        f154861e = 604800000L;
        f154862f = new CopyOnWriteArrayList();
    }

    public final void a(SnsInfo snsInfo, int i16) {
        String str;
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        SnsMethodCalculate.markStartTimeMs("clickWsFriendDetails", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        if (e(snsInfo, "clickWsFriendDetails")) {
            SnsMethodCalculate.markEndTimeMs("clickWsFriendDetails", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            return;
        }
        String userName = snsInfo.getUserName();
        kotlin.jvm.internal.o.d(userName);
        String strD = d(userName);
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = f154858b;
        String string = r4Var2.getString(strD, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(string)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", first clickWsFriendDetails and record, now = " + jCurrentTimeMillis, null);
            long j16 = snsInfo.field_snsId;
            String strH = pw3.x0.h(kc.c());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[clickWsFriendDetails] report27795 feedId = " + snsInfo.field_snsId + ", userName = " + userName + ", scene = " + i16 + ", session = " + strH, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 2, Long.valueOf(snsInfo.field_snsId), userName, strH, Integer.valueOf(i16), 1);
            SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            r4Var2.A(strD, userName + ',' + jCurrentTimeMillis + ",-1,0," + j16 + ",2");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", second clickWsFriendDetails and record, now = " + jCurrentTimeMillis, null);
            k8 k8VarA = k8.f154608g.a(string);
            if (jCurrentTimeMillis - k8VarA.b() > f154861e) {
                String strH2 = pw3.x0.h(kc.c());
                StringBuilder sb6 = new StringBuilder("[clickWsFriendDetails] report27795 feedId = ");
                str = strD;
                r4Var = r4Var2;
                sb6.append(snsInfo.field_snsId);
                sb6.append(", userName = ");
                sb6.append(userName);
                sb6.append(", scene = ");
                sb6.append(i16);
                sb6.append(", session = ");
                sb6.append(strH2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", sb6.toString(), null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 2, Long.valueOf(snsInfo.field_snsId), userName, strH2, Integer.valueOf(i16), 1);
            } else {
                str = strD;
                r4Var = r4Var2;
            }
            k8VarA.c(jCurrentTimeMillis);
            k8VarA.e(snsInfo.field_snsId);
            k8VarA.d(2);
            r4Var.A(str, k8VarA.toString());
        }
        SnsMethodCalculate.markEndTimeMs("clickWsFriendDetails", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
    }

    public final void b(SnsInfo snsInfo, int i16) {
        String str;
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        SnsMethodCalculate.markStartTimeMs("doWsFriendInteractive", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        if (e(snsInfo, "doWsFriendInteractive")) {
            SnsMethodCalculate.markEndTimeMs("doWsFriendInteractive", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            return;
        }
        String userName = snsInfo.getUserName();
        kotlin.jvm.internal.o.d(userName);
        String strD = d(userName);
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = f154858b;
        String string = r4Var2.getString(strD, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(string)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", first doWsFriendInteractive and record, now = " + jCurrentTimeMillis, null);
            long j16 = snsInfo.field_snsId;
            String strH = pw3.x0.h(kc.c());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[doWsFriendInteractive] report27795 feedId = " + snsInfo.field_snsId + ", userName = " + userName + ", scene = " + i16 + ", session = " + strH, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 3, Long.valueOf(snsInfo.field_snsId), userName, strH, Integer.valueOf(i16), 1);
            SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            r4Var2.A(strD, userName + ',' + jCurrentTimeMillis + ",-1,0," + j16 + ",3");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", second doWsFriendInteractive and record, now = " + jCurrentTimeMillis, null);
            k8 k8VarA = k8.f154608g.a(string);
            if (jCurrentTimeMillis - k8VarA.b() > f154861e) {
                String strH2 = pw3.x0.h(kc.c());
                StringBuilder sb6 = new StringBuilder("[doWsFriendInteractive] report27795 feedId = ");
                str = strD;
                r4Var = r4Var2;
                sb6.append(snsInfo.field_snsId);
                sb6.append(", userName = ");
                sb6.append(userName);
                sb6.append(", scene = ");
                sb6.append(i16);
                sb6.append(", session = ");
                sb6.append(strH2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", sb6.toString(), null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 3, Long.valueOf(snsInfo.field_snsId), userName, strH2, Integer.valueOf(i16), 1);
            } else {
                str = strD;
                r4Var = r4Var2;
            }
            k8VarA.c(jCurrentTimeMillis);
            k8VarA.e(snsInfo.field_snsId);
            k8VarA.d(3);
            r4Var.A(str, k8VarA.toString());
        }
        SnsMethodCalculate.markEndTimeMs("doWsFriendInteractive", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
    }

    public final void c(SnsInfo snsInfo, int i16) {
        k8 k8Var;
        SnsMethodCalculate.markStartTimeMs("forwardWsFriendContent", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        if (e(snsInfo, "forwardWsFriendContent")) {
            SnsMethodCalculate.markEndTimeMs("forwardWsFriendContent", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            return;
        }
        String userName = snsInfo.getUserName();
        kotlin.jvm.internal.o.d(userName);
        String strD = d(userName);
        com.tencent.mm.sdk.platformtools.r4 r4Var = f154858b;
        String string = r4Var.getString(strD, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(string)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", first forwardWsFriendContent and record, now = " + jCurrentTimeMillis, null);
            long j16 = snsInfo.field_snsId;
            String strH = pw3.x0.h(kc.c());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[doWsFriendInteractive] report27795 feedId = " + snsInfo.field_snsId + ", userName = " + userName + ", scene = " + i16 + ", session = " + strH, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 4, Long.valueOf(snsInfo.field_snsId), userName, strH, Integer.valueOf(i16), 1);
            SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
            r4Var.A(strD, userName + ',' + jCurrentTimeMillis + ",-1,0," + j16 + ",4");
        } else {
            k8 k8VarA = k8.f154608g.a(string);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + userName + ", first forwardWsFriendContent and record, now = " + jCurrentTimeMillis, null);
            if (jCurrentTimeMillis - k8VarA.b() > f154861e) {
                String strH2 = pw3.x0.h(kc.c());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[doWsFriendInteractive] report27795 feedId = " + snsInfo.field_snsId + ", userName = " + userName + ", scene = " + i16 + ", session = " + strH2, null);
                k8Var = k8VarA;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27795, 4, Long.valueOf(snsInfo.field_snsId), userName, strH2, Integer.valueOf(i16), 1);
            } else {
                k8Var = k8VarA;
            }
            k8Var.c(jCurrentTimeMillis);
            k8Var.e(snsInfo.field_snsId);
            k8Var.d(4);
            r4Var.A(strD, k8Var.toString());
        }
        SnsMethodCalculate.markEndTimeMs("forwardWsFriendContent", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
    }

    public final String d(String str) {
        SnsMethodCalculate.markStartTimeMs("generateMMKVKey", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        String str2 = "key_prefix_username_" + str;
        SnsMethodCalculate.markEndTimeMs("generateMMKVKey", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        return str2;
    }

    public final boolean e(SnsInfo snsInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("isSnsInfoInValid", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsWsFoldManager", "[" + str + "] snsInfo empty and return function", null);
            SnsMethodCalculate.markEndTimeMs("isSnsInfoInValid", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            return true;
        }
        if (!snsInfo.isWsFeedType()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsWsFoldManager", "[" + str + "] snsInfo is not wsFeedType and return function", null);
        }
        if (!TextUtils.isEmpty(snsInfo.getUserName())) {
            SnsMethodCalculate.markEndTimeMs("isSnsInfoInValid", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsWsFoldManager", "[" + str + "] userName empty and return function", null);
        SnsMethodCalculate.markEndTimeMs("isSnsInfoInValid", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.q7.f():void");
    }
}
