package com.tencent.mm.plugin.appbrand.appstorage;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.r4;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import nt0.s7;

/* loaded from: classes8.dex */
public final class b extends s7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71739a;

    /* renamed from: b, reason: collision with root package name */
    public final f f71740b;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f71741c;

    /* renamed from: d, reason: collision with root package name */
    public final long f71742d;

    public b(String appid, String encryptMMKVStorageSecretKey) {
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(encryptMMKVStorageSecretKey, "encryptMMKVStorageSecretKey");
        this.f71739a = appid;
        this.f71740b = f.f71766i.b(new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appid)).longValue(), appid, encryptMMKVStorageSecretKey, null);
        this.f71741c = f0.f71774h.a(new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appid)).longValue());
        this.f71742d = new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appid)).longValue();
    }

    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrandEncryptKVStorageTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        String appId = this.f71739a;
        kotlin.jvm.internal.o.g(appId, "appId");
        StringBuilder sb6 = new StringBuilder();
        sb6.append("keyHadFinishTransfer");
        sb6.append('#');
        long j16 = this.f71742d;
        sb6.append(j16);
        sb6.append('#');
        sb6.append(appId);
        boolean z16 = false;
        if (sharedPreferencesD.getBoolean(sb6.toString(), false)) {
            kotlin.jvm.internal.o.g(appId, "appId");
            if (!r4.G().getBoolean("keyHadFinishTransferToEncryptMMKV#" + j16 + '#' + appId, false)) {
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "needTransfer " + z16, null);
        return z16;
    }

    @Override // nt0.s7
    public void c(int i16) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        boolean z16;
        char c16;
        boolean z17;
        boolean z18;
        int i17;
        int i18;
        char c17;
        a aVar;
        boolean z19;
        c cVar = c.f71746a;
        synchronized (cVar) {
            h9.aa().getClass();
            h9.Ra();
            z16 = c.f71747b;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "[transfer] isNeedTransfer = false", null);
            return;
        }
        synchronized (cVar) {
            h9.aa().getClass();
            h9.Ra();
            c16 = 0;
            z17 = c.f71748c == 2;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "rollback phases, clear [had transfer to encrypt mmkv] flag", null);
            long j16 = this.f71742d;
            String appId = this.f71739a;
            kotlin.jvm.internal.o.g(appId, "appId");
            r4.G().putBoolean("hadTransferToEncryptMMKV#" + j16 + '#' + appId, false);
            this.f71740b.a(this.f71739a);
            return;
        }
        long j17 = this.f71742d;
        String appId2 = this.f71739a;
        kotlin.jvm.internal.o.g(appId2, "appId");
        boolean z26 = r4.G().getBoolean("hadTransferToEncryptMMKV#" + j17 + '#' + appId2, false);
        if (z26) {
            synchronized (cVar) {
                h9.aa().getClass();
                h9.Ra();
                z19 = c.f71748c == 3;
            }
            if (z19) {
                d();
                long j18 = this.f71742d;
                String appId3 = this.f71739a;
                kotlin.jvm.internal.o.g(appId3, "appId");
                r4.G().putBoolean("keyHadFinishTransferToEncryptMMKV#" + j18 + '#' + appId3, true);
                return;
            }
        }
        if (z26) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "[transfer] had transfer to encrypt mmkv, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "start transfer", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "clear MMKV", null);
        this.f71740b.a(this.f71739a);
        f0 f0Var = this.f71741c;
        String appId4 = this.f71739a;
        f0Var.getClass();
        kotlin.jvm.internal.o.g(appId4, "appId");
        int[] iArrF = z1.f(appId4, f0Var.f71778f, f0Var.f71779g);
        int iA = this.f71741c.A(this.f71739a);
        int length = iArrF.length;
        long j19 = 0;
        long j26 = 0;
        int i19 = 0;
        int i26 = 0;
        while (i19 < length) {
            int i27 = iArrF[i19];
            f0 f0Var2 = this.f71741c;
            String str = this.f71739a;
            int[] iArr = iArrF;
            Object obj = f0Var2.p(i27, str)[c16];
            ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
            if (arrayList == null || arrayList.size() == 0) {
                aVar = new a(0L, 0L, 0);
                i18 = iA;
                i17 = length;
                c17 = 2;
                j19 += aVar.f71731a;
                j26 += aVar.f71732b;
                i26 += aVar.f71733c;
                i19++;
                iArrF = iArr;
                length = i17;
                iA = i18;
                c16 = 0;
            } else {
                i17 = length;
                i18 = iA;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "[transfer] key size = " + arrayList.size(), null);
                Iterator it = arrayList.iterator();
                long j27 = 0;
                long jCurrentTimeMillis2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    String str2 = next instanceof String ? (String) next : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    Object[] objArrN = f0Var2.n(i27, str, str2);
                    long jCurrentTimeMillis4 = j27 + (System.currentTimeMillis() - jCurrentTimeMillis3);
                    Iterator it5 = it;
                    Object obj2 = objArrN[1];
                    String str3 = str;
                    Object obj3 = objArrN[2];
                    f0 f0Var3 = f0Var2;
                    if (!kotlin.jvm.internal.o.b(str2, "") && objArrN[0] == n1.NONE && (obj2 instanceof String) && (obj3 instanceof String)) {
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        this.f71740b.l(i27, this.f71739a, str2, (String) obj2, (String) obj3);
                        jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis5;
                    }
                    j27 = jCurrentTimeMillis4;
                    it = it5;
                    str = str3;
                    f0Var2 = f0Var3;
                }
                c17 = 2;
                aVar = new a(j27, jCurrentTimeMillis2, arrayList.size());
                j19 += aVar.f71731a;
                j26 += aVar.f71732b;
                i26 += aVar.f71733c;
                i19++;
                iArrF = iArr;
                length = i17;
                iA = i18;
                c16 = 0;
            }
        }
        int i28 = iA;
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (5000 < jCurrentTimeMillis6) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 10L);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 9L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "finish transfer, cost total time= " + jCurrentTimeMillis6 + " ms read time = " + j19 + " ms, write time = " + j26 + " ms", null);
        int iA2 = this.f71740b.A(this.f71739a);
        f fVar = this.f71740b;
        String appId5 = this.f71739a;
        fVar.getClass();
        kotlin.jvm.internal.o.g(appId5, "appId");
        int iF = fVar.f71772g.f(appId5);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "newbytes =" + iA2 + " oldbytes =" + i28 + "  newsize =" + iF + "  oldsize =" + i26 + ' ', null);
        boolean z27 = iA2 == i28;
        boolean z28 = iF == i26;
        if (z27 && z28) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 1L);
        } else if (!z27 && !z28) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 4L);
        } else if (!z27) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 3L);
        } else if (!z28) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1817L, 2L);
        }
        if (iF != i26) {
            IllegalStateException illegalStateException = new IllegalStateException("tansfer failed ");
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z18 = false;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandEncryptKVStorageTransfer", illegalStateException, "transfer failed", new Object[0]);
        } else {
            z18 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "finish transfer, prev ", null);
        String appId6 = this.f71739a;
        kotlin.jvm.internal.o.g(appId6, "appId");
        r4 r4VarG = r4.G();
        StringBuilder sb6 = new StringBuilder("hadTransferToEncryptMMKV#");
        long j28 = this.f71742d;
        sb6.append(j28);
        sb6.append('#');
        sb6.append(appId6);
        r4VarG.putBoolean(sb6.toString(), true);
        synchronized (c.f71746a) {
            h9.aa().getClass();
            h9.Ra();
            if (c.f71748c == 3) {
                z18 = true;
            }
        }
        if (z18) {
            d();
            r4.G().putBoolean("keyHadFinishTransferToEncryptMMKV#" + j28 + '#' + appId6, true);
        }
    }

    public final void d() {
        String appId = this.f71739a;
        kotlin.jvm.internal.o.g(appId, "appId");
        r4 r4VarG = r4.G();
        StringBuilder sb6 = new StringBuilder("keyHadCleanNoEncryptMMKVData#");
        long j16 = this.f71742d;
        sb6.append(j16);
        sb6.append('#');
        sb6.append(appId);
        if (r4VarG.getBoolean(sb6.toString(), false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "[transfer] had clear old scheme data, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransfer", "[transfer] clear old scheme data", null);
        this.f71741c.a(appId);
        kotlin.jvm.internal.o.g(appId, "appId");
        r4.G().putBoolean("keyHadCleanNoEncryptMMKVData#" + j16 + '#' + appId, true);
    }
}
