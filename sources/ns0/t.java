package ns0;

import android.util.SparseArray;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.maas.MJMaasNativeVersion;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.autogen.mmdata.rpt.MaasSdkResStruct;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import eo.d0;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import ph5.g0;
import ph5.n0;
import v55.c1;
import v55.y;
import zj0.m0;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: c */
    public static boolean f313990c;

    /* renamed from: a */
    public static final t f313988a = new t();

    /* renamed from: b */
    public static final int f313989b = z.f182633r;

    /* renamed from: d */
    public static final ReentrantLock f313991d = new ReentrantLock();

    /* renamed from: e */
    public static final ReentrantLock f313992e = new ReentrantLock();

    /* renamed from: f */
    public static String f313993f = "#MaasSdkVersion:not_load";

    static {
        MMCrashReportContents.T.f(j.f313979d);
        MMBugReportContents.f50582k.f50785n.f(k.f313980d);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(ns0.t r20) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ns0.t.a(ns0.t):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ns0.t.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ns0.h c(java.util.List r20, int r21) {
        /*
            r19 = this;
            r0 = r20
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "findCompatibleChain: from "
            r1.<init>(r2)
            r2 = r21
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "MicroMsg.MaasSdkResMgr"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            ns0.h r1 = new ns0.h
            r1.<init>()
            int r5 = r20.size()
            r6 = -1
            r7 = r4
        L23:
            if (r2 >= r5) goto La9
            java.lang.Object r8 = r0.get(r2)
            ns0.g r8 = (ns0.g) r8
            java.lang.String r9 = ", "
            if (r7 != 0) goto L37
            boolean r10 = r8.c()
            if (r10 == 0) goto L3e
            r6 = r2
            goto L3d
        L37:
            int r10 = r8.f313970c
            int r11 = r7.f313971d
            if (r10 != r11) goto L85
        L3d:
            r7 = r8
        L3e:
            if (r7 == 0) goto L82
            java.util.LinkedList r10 = r1.f313974a
            r10.add(r7)
            int r8 = r7.f313971d
            int r11 = r7.f313970c
            if (r8 != r11) goto L82
            java.util.Collections.reverse(r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "findCompatibleChain: find index:["
            r0.<init>(r5)
            r0.append(r6)
            r0.append(r9)
            r0.append(r2)
            java.lang.String r2 = "], subtype:["
            r0.append(r2)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            ns0.n r16 = ns0.n.f313983d
            r17 = 31
            r18 = 0
            java.lang.String r2 = ph5.n0.e0(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            return r1
        L82:
            int r2 = r2 + 1
            goto L23
        L85:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "findCompatibleChain: version error "
            r1.<init>(r2)
            int r2 = r8.f313970c
            r1.append(r2)
            r1.append(r9)
            int r2 = r7.f313971d
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r3, r1, r4)
            int r6 = r6 + 1
            r1 = r19
            ns0.h r0 = r1.c(r0, r6)
            return r0
        La9:
            r1 = r19
            java.lang.String r0 = "findCompatibleChain: can not find any compatible chain"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ns0.t.c(java.util.List, int):ns0.h");
    }

    public final h d() {
        MaasSdkResStruct maasSdkResStruct = new MaasSdkResStruct();
        maasSdkResStruct.f56140d = f313989b;
        maasSdkResStruct.f56143g = 2;
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList = new ArrayList();
        String str = i.f313975a;
        boolean z16 = false;
        Iterable<x1> iterableT = w6.t(i.f313976b, false);
        if (iterableT != null) {
            for (x1 x1Var : iterableT) {
                int iO = x8.O(x1Var.f199918b, -1);
                if (iO >= 0) {
                    StringBuilder sb6 = new StringBuilder();
                    String str2 = i.f313975a;
                    sb6.append(i.f313976b);
                    sb6.append('/');
                    sb6.append(x1Var.f199918b);
                    sb6.append("/config.json");
                    String jsonFile = sb6.toString();
                    g gVar = new g();
                    kotlin.jvm.internal.o.g(jsonFile, "jsonFile");
                    try {
                        gVar.a(new JSONObject(w6.N(jsonFile)));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BaseJsonObject", e16, "", new Object[0]);
                    }
                    if (gVar.d()) {
                        gVar.f313968a = iO;
                        arrayList.add(gVar);
                        sparseArray.put(iO, gVar);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            g0.t(arrayList, new o());
        }
        m2.j("MicroMsg.MaasSdkResMgr", "mergeBin: list ".concat(n0.e0(arrayList, null, null, null, 0, null, p.f313984d, 31, null)), null);
        h hVarC = c(arrayList, 0);
        if (hVarC != null && hVarC.b() && hVarC.f313974a.size() > 0) {
            z16 = true;
        }
        ms0.k.a(maasSdkResStruct, z16);
        return hVarC;
    }

    public final String e(String str) {
        try {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
            if (w6.k(str)) {
                byte[] bArr = new byte[4096];
                InputStream inputStreamF = w6.F(str);
                try {
                    for (int i16 = inputStreamF.read(bArr); i16 > 0; i16 = inputStreamF.read(bArr)) {
                        messageDigest.update(bArr, 0, i16);
                    }
                    ai5.b.a(inputStreamF, null);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("getSha1: cost ");
                    boolean z17 = x8.f182599a;
                    sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    m2.j("MicroMsg.MaasSdkResMgr", sb6.toString(), null);
                    return x8.l(bArrDigest);
                } finally {
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MaasSdkResMgr", th6, "getSha1 error", new Object[0]);
        }
        return null;
    }

    public final String f() {
        StringBuilder sb6 = new StringBuilder();
        String str = i.f313975a;
        sb6.append(i.f313978d);
        sb6.append("/libMaasSDK.so");
        return sb6.toString();
    }

    public final boolean g() {
        h hVarD;
        if (!z.f182626k) {
            m2.s("MicroMsg.MaasSdkResMgr", "isValid: work on arm64", null);
            return false;
        }
        if (a0.c()) {
            if (eo.q.b("maas")) {
                m2.j("MicroMsg.MaasSdkResMgr", "isValid: gp_version, has plugin installed", null);
                return true;
            }
            m2.j("MicroMsg.MaasSdkResMgr", "isValid: gp_version, plugin not installed", null);
            return false;
        }
        m2.j("MicroMsg.MaasSdkResMgr", "isValid: isLoaded:" + f313990c, null);
        if (f313990c) {
            return true;
        }
        u uVar = u.f313994a;
        boolean zC = uVar.c();
        int i16 = uVar.a().getInt("KEY_SDK_COMPAT_VERSION", 0);
        boolean zK = w6.k(f());
        StringBuilder sb6 = new StringBuilder("mergeBin: need update ");
        sb6.append(zC);
        sb6.append(", ");
        sb6.append(i16);
        sb6.append(", target version ");
        int i17 = f313989b;
        sb6.append(i17);
        sb6.append(", currentSha1:");
        sb6.append(uVar.b());
        sb6.append(", file:");
        sb6.append(zK);
        m2.j("MicroMsg.MaasSdkResMgr", sb6.toString(), null);
        boolean z16 = (!zC && i16 == i17 && zK) || ((hVarD = d()) != null && hVarD.b() && hVarD.f313974a.size() > 0);
        if (!z16) {
            if (System.currentTimeMillis() - uVar.a().getLong("KEY_LAST_ENTRANCE_CHECK", 0L) >= 43200000) {
                m2.j("MicroMsg.MaasSdkResMgr", "isValid: do check", null);
                uVar.a().putLong("KEY_LAST_ENTRANCE_CHECK", System.currentTimeMillis());
                ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(103);
            }
        }
        return z16;
    }

    public final boolean h() {
        if (!z.f182626k) {
            m2.s("MicroMsg.MaasSdkResMgr", "load sdk only arm64", null);
            return false;
        }
        m2.j("MicroMsg.MaasSdkResMgr", "loadSdk: isLoaded:" + f313990c, null);
        if (f313990c) {
            return true;
        }
        bv4.m mVarC = bv4.n0.c(m0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        m0.Hf((m0) mVarC, "mjtc_load_so", null, 2, null);
        ReentrantLock reentrantLock = f313991d;
        reentrantLock.lock();
        ReentrantLock reentrantLock2 = f313992e;
        reentrantLock2.lock();
        try {
            if (!f313990c) {
                b();
            }
            reentrantLock.unlock();
            reentrantLock2.unlock();
            MaasSdkResStruct maasSdkResStruct = new MaasSdkResStruct();
            int i16 = f313989b;
            maasSdkResStruct.f56140d = i16;
            maasSdkResStruct.f56143g = 1;
            u uVar = u.f313994a;
            int i17 = uVar.a().getInt("KEY_SDK_LOAD_START", 0) - uVar.a().getInt("KEY_SDK_LOAD_END", 0);
            maasSdkResStruct.f56141e = uVar.a().getInt("KEY_SDK_COMPAT_VERSION", 0);
            maasSdkResStruct.f56145i = i17;
            maasSdkResStruct.f56146j = uVar.a().getInt("KEY_SDK_RES_VERSION", 0);
            maasSdkResStruct.f56147k = maasSdkResStruct.b("Sha1", uVar.b(), true);
            int i18 = uVar.a().getInt("KEY_SDK_COMPAT_VERSION", 0);
            m2.j("MicroMsg.MaasSdkResMgr", "loadSdk: load fail count:" + i17 + "; compat version " + i18, null);
            if (i17 > 1) {
                ms0.k.a(maasSdkResStruct, false);
                return false;
            }
            if (i18 != i16) {
                ms0.k.a(maasSdkResStruct, false);
                return false;
            }
            if (!w6.k(f())) {
                return false;
            }
            m2.j("MicroMsg.MaasSdkResMgr", "loadSdk: start", null);
            f313990c = true;
            uVar.a().putInt("KEY_SDK_LOAD_START", uVar.a().getInt("KEY_SDK_LOAD_START", 0) + 1);
            if (kotlin.jvm.internal.o.b(c1.f378898a.d(y.RepairerConfig_Maas_LoadSoFromSdCard_Int, 0), 1)) {
                m2.s("MicroMsg.MaasSdkResMgr", "loadSdkNoLock: load from sd card", null);
                ah0.v.V(s.f313987d);
                d0.c(i.f313975a);
            } else {
                d0.c(i.f313978d);
            }
            d0.n("MaasSDK");
            uVar.a().putInt("KEY_SDK_LOAD_END", uVar.a().getInt("KEY_SDK_LOAD_END", 0) + 1);
            m2.j("MicroMsg.MaasSdkResMgr", "loadSdk: end", null);
            ms0.k.a(maasSdkResStruct, true);
            f313993f = "#MaasSdkVersion:" + MJMaasNativeVersion.a();
            bv4.m mVarC2 = bv4.n0.c(m0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            m0.Pf((m0) mVarC2, "mjtc_load_so", null, null, null, 14, null);
            return true;
        } catch (Throwable th6) {
            reentrantLock.unlock();
            reentrantLock2.unlock();
            throw th6;
        }
    }

    public final boolean i(int i16, String str) throws Throwable {
        MaasSdkResStruct maasSdkResStruct = new MaasSdkResStruct();
        maasSdkResStruct.f56140d = f313989b;
        maasSdkResStruct.f56143g = 4;
        maasSdkResStruct.f56144h = i16;
        if (str == null) {
            m2.s("MicroMsg.MaasSdkResMgr", "unzipRes: path is null", null);
            ms0.k.a(maasSdkResStruct, false);
            return false;
        }
        String str2 = i.f313977c;
        w6.f(str2);
        w6.v(str2);
        int iR = w6.R(str, str2);
        if (iR != 0) {
            m2.s("MicroMsg.MaasSdkResMgr", "unzipRes: unzip failed " + iR, null);
            ms0.k.a(maasSdkResStruct, false);
            return false;
        }
        String jsonFile = str2 + "/config.json";
        g gVar = new g();
        kotlin.jvm.internal.o.g(jsonFile, "jsonFile");
        try {
            gVar.a(new JSONObject(w6.N(jsonFile)));
        } catch (Exception e16) {
            m2.n("MicroMsg.BaseJsonObject", e16, "", new Object[0]);
        }
        if (!gVar.d()) {
            m2.s("MicroMsg.MaasSdkResMgr", "unzipRes: config is invalid " + gVar, null);
            ms0.k.a(maasSdkResStruct, false);
            return false;
        }
        maasSdkResStruct.f56141e = gVar.f313969b;
        maasSdkResStruct.f56146j = gVar.f313970c;
        maasSdkResStruct.f56147k = maasSdkResStruct.b("Sha1", gVar.f313972e, true);
        if (!x8.D0(e(str2 + "/bin"), gVar.f313972e)) {
            ms0.k.a(maasSdkResStruct, false);
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        String str3 = i.f313976b;
        sb6.append(str3);
        sb6.append('/');
        sb6.append(i16);
        String string = sb6.toString();
        w6.f(string);
        w6.v(str3);
        w6.b(str2, string);
        if (gVar.c()) {
            r4 r4VarH = r4.H("maas_sdk");
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            r4VarH.putLong("KEY_RES_UPDATE_TIME", System.currentTimeMillis());
        }
        ms0.k.a(maasSdkResStruct, true);
        return true;
    }
}
