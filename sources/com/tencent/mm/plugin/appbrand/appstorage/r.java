package com.tencent.mm.plugin.appbrand.appstorage;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.s7;

/* loaded from: classes8.dex */
public final class r extends s7 {

    /* renamed from: e, reason: collision with root package name */
    public static final p f71901e = new p(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f71902a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f71903b;

    /* renamed from: c, reason: collision with root package name */
    public final long f71904c;

    /* renamed from: d, reason: collision with root package name */
    public final r4 f71905d;

    public r(String appid) {
        kotlin.jvm.internal.o.g(appid, "appid");
        this.f71902a = appid;
        this.f71903b = f0.f71774h.a(new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appid)).longValue());
        this.f71904c = new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appid)).longValue();
        r4 r4VarM = r4.M("AppBrandKVStorageTransfer");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        this.f71905d = r4VarM;
    }

    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrandKVStorageTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        p pVar = f71901e;
        kotlin.jvm.internal.o.d(sharedPreferencesD);
        boolean z16 = !pVar.b(sharedPreferencesD, this.f71904c, this.f71902a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "needTransfer " + z16, null);
        return z16;
    }

    @Override // nt0.s7
    public void c(int i16) {
        boolean z16;
        boolean z17;
        int i17;
        SharedPreferences sharedPreferences;
        int i18;
        q qVar;
        boolean z18;
        r rVar = this;
        s sVar = s.f71910a;
        synchronized (sVar) {
            h9.aa().getClass();
            h9.Ra();
            z16 = s.f71911b;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "[transfer] isNeedTransfer = false", null);
            return;
        }
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        char c16 = 0;
        if (sVar.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "rollback phases, clear [had transfer to mmkv] flag", null);
            kotlin.jvm.internal.o.d(sharedPreferencesD);
            rVar.f(sharedPreferencesD, false);
            rVar.f71903b.a(rVar.f71902a);
            return;
        }
        p pVar = f71901e;
        kotlin.jvm.internal.o.d(sharedPreferencesD);
        boolean zC = pVar.c(sharedPreferencesD, rVar.f71904c, rVar.f71902a);
        if (zC) {
            synchronized (sVar) {
                h9.aa().getClass();
                h9.Ra();
                z18 = s.f71912c == 3;
            }
            if (z18) {
                rVar.d(sharedPreferencesD);
                rVar.e(sharedPreferencesD);
                return;
            }
        }
        if (zC) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "[transfer] had transfer to mmkv, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "start transfer", null);
        long j16 = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "clear MMKV", null);
        rVar.f71903b.a(rVar.f71902a);
        n nVarFa = h9.fa();
        int[] iArrF = z1.f(rVar.f71902a, nVarFa.f71875e, nVarFa.f71876f);
        int iA = h9.fa().A(rVar.f71902a);
        int length = iArrF.length;
        int i19 = 0;
        int i26 = 0;
        long j17 = 0;
        while (i26 < length) {
            int i27 = iArrF[i26];
            n nVarFa2 = h9.fa();
            int[] iArr = iArrF;
            String str = rVar.f71902a;
            Object obj = nVarFa2.p(i27, str)[c16];
            ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
            if (arrayList == null || arrayList.size() == 0) {
                qVar = new q(0L, 0L, 0);
                sharedPreferences = sharedPreferencesD;
                i18 = iA;
                i17 = length;
                j16 += qVar.f71898a;
                j17 += qVar.f71899b;
                i19 += qVar.f71900c;
                i26++;
                c16 = 0;
                rVar = this;
                iArrF = iArr;
                length = i17;
                sharedPreferencesD = sharedPreferences;
                iA = i18;
            } else {
                i17 = length;
                sharedPreferences = sharedPreferencesD;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "[transfer] key size = " + arrayList.size(), null);
                Iterator it = arrayList.iterator();
                long j18 = 0;
                long jCurrentTimeMillis2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    String str2 = next instanceof String ? (String) next : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    Iterator it5 = it;
                    Object[] objArrN = h9.fa().n(i27, str, str2);
                    String str3 = str;
                    kotlin.jvm.internal.o.f(objArrN, "get(...)");
                    long jCurrentTimeMillis4 = j18 + (System.currentTimeMillis() - jCurrentTimeMillis3);
                    int i28 = iA;
                    Object obj2 = objArrN[1];
                    Object obj3 = objArrN[2];
                    if (!kotlin.jvm.internal.o.b(str2, "") && objArrN[0] == n1.NONE && (obj2 instanceof String) && (obj3 instanceof String)) {
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        rVar.f71903b.l(i27, rVar.f71902a, str2, (String) obj2, (String) obj3);
                        jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis5;
                    }
                    it = it5;
                    str = str3;
                    j18 = jCurrentTimeMillis4;
                    iA = i28;
                }
                i18 = iA;
                qVar = new q(j18, jCurrentTimeMillis2, arrayList.size());
                j16 += qVar.f71898a;
                j17 += qVar.f71899b;
                i19 += qVar.f71900c;
                i26++;
                c16 = 0;
                rVar = this;
                iArrF = iArr;
                length = i17;
                sharedPreferencesD = sharedPreferences;
                iA = i18;
            }
        }
        SharedPreferences sharedPreferences2 = sharedPreferencesD;
        int i29 = iA;
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (5000 < jCurrentTimeMillis6) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 12L);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 11L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "finish transfer, cost total time= " + jCurrentTimeMillis6 + " ms read time = " + j16 + " ms, write time = " + j17 + " ms", null);
        int iA2 = this.f71903b.A(this.f71902a);
        int iF = this.f71903b.f(this.f71902a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "newbytes =" + iA2 + " oldbytes =" + i29 + "  newsize =" + iF + "  oldsize =" + i19 + ' ', null);
        boolean z19 = iA2 == i29;
        boolean z26 = iF == i19;
        if (z19 && z26) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 1L);
        } else if (!z19 && !z26) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 4L);
        } else if (!z19) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 3L);
        } else if (!z26) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1016L, 2L);
        }
        if (iF != i19) {
            IllegalStateException illegalStateException = new IllegalStateException("tansfer failed ");
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandKVStorageTransfer", illegalStateException, "transfer failed", new Object[0]);
        } else {
            z17 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransfer", "finish transfer, prev ", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16335, this.f71902a, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(iA2), Integer.valueOf(this.f71903b.f(this.f71902a)));
        f(sharedPreferences2, true);
        synchronized (s.f71910a) {
            h9.aa().getClass();
            h9.Ra();
            if (s.f71912c == 3) {
                z17 = true;
            }
        }
        if (z17) {
            d(sharedPreferences2);
            e(sharedPreferences2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.SharedPreferences r12) {
        /*
            r11 = this;
            com.tencent.mm.plugin.appbrand.appstorage.p r0 = com.tencent.mm.plugin.appbrand.appstorage.r.f71901e
            java.lang.String r1 = "keyHadCleanOldScheme"
            long r2 = r11.f71904c
            java.lang.String r4 = r11.f71902a
            java.lang.String r5 = r0.a(r1, r2, r4)
            com.tencent.mm.sdk.platformtools.r4 r6 = r11.f71905d
            r7 = 0
            boolean r8 = r6.getBoolean(r5, r7)
            r9 = 1
            if (r8 != 0) goto L2a
            boolean r8 = r12.getBoolean(r5, r7)
            if (r8 == 0) goto L25
            boolean r10 = r6.getBoolean(r5, r7)
            if (r10 != 0) goto L25
            r6.putBoolean(r5, r8)
        L25:
            if (r8 == 0) goto L28
            goto L2a
        L28:
            r5 = r7
            goto L2b
        L2a:
            r5 = r9
        L2b:
            r8 = 0
            java.lang.String r10 = "MicroMsg.AppBrandKVStorageTransfer"
            if (r5 == 0) goto L36
            java.lang.String r12 = "[transfer] had clear old scheme data, return"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r12, r8)
            return
        L36:
            java.lang.String r5 = "[transfer] clear old scheme data"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r5, r8)
            com.tencent.mm.plugin.appbrand.appstorage.n r5 = com.tencent.mm.plugin.appbrand.app.h9.fa()
            r5.getClass()
        L42:
            int r8 = com.tencent.mm.plugin.appbrand.appstorage.z1.f71927a
            if (r7 > r8) goto L4c
            r5.b(r7, r4)
            int r7 = r7 + 1
            goto L42
        L4c:
            java.lang.String r0 = r0.a(r1, r2, r4)
            android.content.SharedPreferences$Editor r12 = r12.edit()
            android.content.SharedPreferences$Editor r12 = r12.putBoolean(r0, r9)
            r12.apply()
            r6.putBoolean(r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.r.d(android.content.SharedPreferences):void");
    }

    public final void e(SharedPreferences sharedPreferences) {
        String strA = f71901e.a("keyHadFinishTransfer", this.f71904c, this.f71902a);
        sharedPreferences.edit().putBoolean(strA, true).apply();
        this.f71905d.putBoolean(strA, true);
    }

    public final void f(SharedPreferences sharedPreferences, boolean z16) {
        String strA = f71901e.a("hadTransferToMMKV", this.f71904c, this.f71902a);
        sharedPreferences.edit().putBoolean(strA, z16).apply();
        this.f71905d.putBoolean(strA, z16);
    }
}
