package rg0;

import android.os.StatFs;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i9;
import com.tencent.mm.storage.n2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.z2;
import com.tencent.mm.storage.z9;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class b0 {

    /* renamed from: t */
    public static final HashMap f345453t;

    /* renamed from: a */
    public final n2 f345454a;

    /* renamed from: c */
    public final String f345456c;

    /* renamed from: d */
    public String f345457d;

    /* renamed from: e */
    public String f345458e;

    /* renamed from: g */
    public r2 f345460g;

    /* renamed from: h */
    public i9 f345461h;

    /* renamed from: i */
    public z9 f345462i;

    /* renamed from: j */
    public ConcurrentHashMap f345463j;

    /* renamed from: m */
    public long f345466m;

    /* renamed from: n */
    public long f345467n;

    /* renamed from: o */
    public long f345468o;

    /* renamed from: b */
    public final l0 f345455b = new l0();

    /* renamed from: f */
    public xu4.a0 f345459f = null;

    /* renamed from: k */
    public boolean f345464k = false;

    /* renamed from: l */
    public final ConcurrentHashMap f345465l = new ConcurrentHashMap();

    /* renamed from: p */
    public long f345469p = 0;

    /* renamed from: q */
    public volatile Boolean f345470q = null;

    /* renamed from: r */
    public final k0 f345471r = new k0(this, null);

    /* renamed from: s */
    public long f345472s = 0;

    static {
        HashMap map = new HashMap();
        f345453t = map;
        map.put(-518839183, new i0());
        map.put(-584410477, new j0());
    }

    public b0() {
        this.f345466m = -1L;
        this.f345467n = -1L;
        this.f345468o = -1L;
        ((rd5.t0) rd5.t0.f344539d).p(new b0$$a());
        String str = z2.f184811a;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        n2 n2Var = new n2(str + "systemInfo.cfg");
        String str2 = (String) n2Var.a(CdnLogic.kAppTypeFestivalVideo);
        if (str2 != null) {
            vn.p pVarA = vn.p.a();
            String str3 = pVarA.f384884a.get(Integer.valueOf(CdnLogic.kAppTypeFestivalVideo));
            if (!((String) (str3 == null ? "" : str3)).equals(str2)) {
                pVarA.b(CdnLogic.kAppTypeFestivalVideo, str2);
            }
        }
        try {
            StatFs statFs = new StatFs(eo.m.a().getPath());
            this.f345467n = statFs.getBlockSizeLong();
            this.f345466m = statFs.getBlockCountLong();
            this.f345468o = statFs.getAvailableBlocksLong();
            m2.j("MMKernel.CoreStorage", "CheckData path[%s] blocksize:%s blockcount:%s availcount:%s", eo.m.a().getAbsolutePath(), Long.valueOf(this.f345467n), Long.valueOf(this.f345466m), Long.valueOf(this.f345468o));
        } catch (Exception e16) {
            m2.e("MMKernel.CoreStorage", "check data size failed :%s", e16.getMessage());
        }
        this.f345454a = n2Var;
        l lVar = m.f345538u;
        synchronized (lVar) {
            lVar.f345535c = n2Var;
        }
        String str4 = z2.f184811a;
        File file2 = new File(vj0.b.f0());
        boolean zB = eo.i.b();
        m2.j("MMKernel.CoreStorage", "summer buildSysPath sysPath[" + str4 + "] SDCARD_ROOT[" + vj0.b.f0() + "] file.exists:" + file2.exists() + " CUtil.isSDCardAvail():" + zB, null);
        String strD = vj0.b.D();
        File file3 = new File(strD);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        m2.j("MMKernel.CoreStorage", "summer buildSysPath ret sysPath: " + strD, null);
        this.f345456c = strD;
    }

    public static String i(int i16) throws NoSuchAlgorithmException {
        return z2.f184811a + rj.k.g(("mm" + i16).getBytes()) + '/';
    }

    public static byte[] n(r6 r6Var) throws IOException {
        long jZ = r6Var.z();
        if (jZ != 4096 && jZ != 4112) {
            m2.s("MMKernel.CoreStorage", "Invalid length of account file %s: %d", r6Var, Long.valueOf(jZ));
            return null;
        }
        try {
            InputStream inputStreamD = w6.D(r6Var);
            try {
                byte[] bArr = new byte[4096];
                int i16 = 0;
                do {
                    int i17 = inputStreamD.read(bArr, i16, 4096 - i16);
                    if (i17 < 0) {
                        m2.e("MMKernel.CoreStorage", "Early EOF of account file %s: %d", r6Var, Integer.valueOf(i16));
                        inputStreamD.close();
                        return null;
                    }
                    i16 += i17;
                } while (i16 < 4096);
                if (jZ > 4096) {
                    byte[] bArr2 = new byte[16];
                    int i18 = 0;
                    do {
                        int i19 = inputStreamD.read(bArr2, i18, 16 - i18);
                        if (i19 < 0) {
                            m2.e("MMKernel.CoreStorage", "Early EOF of account file %s: %d", r6Var, Integer.valueOf(i18));
                            inputStreamD.close();
                            return null;
                        }
                        i18 += i19;
                    } while (i18 < 16);
                    if (!Arrays.equals(bArr2, rj.k.h(bArr))) {
                        m2.e("MMKernel.CoreStorage", "Failed account file checksum: %s", r6Var);
                        inputStreamD.close();
                        return null;
                    }
                }
                inputStreamD.close();
                return bArr;
            } finally {
            }
        } catch (IOException e16) {
            m2.n("MMKernel.CoreStorage", e16, "Cannot read account file %s", r6Var);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005a A[LOOP:0: B:39:0x0002->B:61:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0059 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(com.tencent.mm.vfs.r6 r8, byte[] r9) throws java.io.IOException {
        /*
            r0 = 0
            r1 = r0
        L2:
            r2 = 3
            if (r1 >= r2) goto L5d
            java.lang.String r2 = "Write account file "
            int r3 = r9.length
            r4 = 1
            r5 = 4096(0x1000, float:5.74E-42)
            r6 = 0
            java.lang.String r7 = "MMKernel.CoreStorage"
            if (r3 == r5) goto L17
            java.lang.String r2 = "Wrong length of data."
            com.tencent.mm.sdk.platformtools.m2.e(r7, r2, r6)
        L15:
            r2 = r0
            goto L57
        L17:
            com.tencent.mm.vfs.r6 r3 = r8.r()
            r3.H()
            java.io.OutputStream r3 = com.tencent.mm.vfs.w6.I(r8)     // Catch: java.io.IOException -> L4c
            r3.write(r9)     // Catch: java.lang.Throwable -> L40
            byte[] r5 = rj.k.h(r9)     // Catch: java.lang.Throwable -> L40
            r3.write(r5)     // Catch: java.lang.Throwable -> L40
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L40
            r5.append(r8)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L40
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r6)     // Catch: java.lang.Throwable -> L40
            r3.close()     // Catch: java.io.IOException -> L4c
            r2 = r4
            goto L57
        L40:
            r2 = move-exception
            if (r3 == 0) goto L4b
            r3.close()     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.io.IOException -> L4c
        L4b:
            throw r2     // Catch: java.io.IOException -> L4c
        L4c:
            r2 = move-exception
            java.lang.String r3 = "Cannot write to account file %s"
            java.lang.Object[] r5 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.n(r7, r2, r3, r5)
            goto L15
        L57:
            if (r2 == 0) goto L5a
            return r4
        L5a:
            int r1 = r1 + 1
            goto L2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rg0.b0.o(com.tencent.mm.vfs.r6, byte[]):boolean");
    }

    public boolean a() {
        Object obj = a3.f199467a.c().get("accountOtherList");
        if ((obj instanceof String ? new String[]{(String) obj} : obj instanceof String[] ? (String[]) obj : null) == null) {
            return false;
        }
        return r4.G().i("C2CErrorToBeRescued", true);
    }

    public final void b(String str) {
        xu4.a0 a0Var = this.f345459f;
        if (a0Var != null) {
            a0Var.p(str);
        }
        this.f345464k = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:346:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x04fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(xu4.f r52, java.util.HashMap r53, boolean r54) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg0.b0.c(xu4.f, java.util.HashMap, boolean):boolean");
    }

    public r2 d() {
        j1.i();
        j1.b().c();
        return this.f345460g;
    }

    public String e() {
        j1.b().c();
        return this.f345457d;
    }

    public String f() {
        return h() + "MicroMsg.db";
    }

    public String g() {
        return h() + "EnMicroMsg.db";
    }

    public String h() {
        j1.b().c();
        return this.f345458e;
    }

    public i9 j() {
        j1.i();
        j1.b().c();
        return this.f345461h;
    }

    public boolean k() {
        String strM = m();
        if (strM == null) {
            return false;
        }
        m2.j("MMKernel.CoreStorage", "hasCorruptedDB : ".concat(strM), null);
        return true;
    }

    public boolean l() {
        String strF0 = vj0.b.f0();
        String str = this.f345456c;
        boolean zStartsWith = str.startsWith(strF0);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - this.f345469p;
        if (zStartsWith) {
            j1.i();
            if (j1.b().m() && j16 > 0 && j16 < 2000) {
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    return true;
                }
            }
        }
        this.f345469p = jCurrentTimeMillis;
        boolean zB = eo.i.b();
        Boolean boolValueOf = Boolean.valueOf(zB);
        j1.i();
        m2.j("MMKernel.CoreStorage", "isSDCardAvail:%b uin:%s toNow:%d sysPath:[%s] sdRoot:[%s], acc init:[%b]", boolValueOf, rj.v.a(j1.b().h()), Long.valueOf(j16), this.f345456c, vj0.b.f0(), Boolean.valueOf(j1.b().m()));
        return zB;
    }

    public String m() {
        r6 r6Var = new r6(this.f345458e + "/ctest", "EnMicroMsg.db");
        if (r6Var.x()) {
            return r6Var.o();
        }
        r6 r6Var2 = new r6(this.f345458e + "/corrupted", "EnMicroMsg.db");
        if (r6Var2.x()) {
            return r6Var2.o();
        }
        String[] strArrD = new r6(this.f345458e).D(new h0(this));
        if (strArrD == null || strArrD.length <= 0) {
            return null;
        }
        String str = strArrD[0];
        for (int i16 = 1; i16 < strArrD.length; i16++) {
            String str2 = strArrD[i16];
            if (str2.compareTo(str) > 0) {
                str = str2;
            }
        }
        return this.f345458e + '/' + str;
    }
}
