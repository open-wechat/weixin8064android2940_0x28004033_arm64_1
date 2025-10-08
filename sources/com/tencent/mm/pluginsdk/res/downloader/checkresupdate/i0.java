package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class i0 {

    /* renamed from: a */
    public final String f179294a;

    /* renamed from: b */
    public final boolean f179295b;

    /* renamed from: c */
    public final boolean f179296c;

    /* renamed from: d */
    public final int f179297d;

    /* renamed from: e */
    public final int f179298e;

    /* renamed from: f */
    public final int f179299f;

    /* renamed from: g */
    public final long f179300g;

    /* renamed from: h */
    public final String f179301h;

    /* renamed from: i */
    public final String f179302i;

    /* renamed from: j */
    public final int f179303j;

    /* renamed from: k */
    public final int f179304k;

    /* renamed from: l */
    public final int f179305l;

    /* renamed from: m */
    public final String f179306m;

    /* renamed from: n */
    public final boolean f179307n;

    /* renamed from: o */
    public final boolean f179308o;

    /* renamed from: p */
    public final String f179309p;

    /* renamed from: q */
    public final byte[] f179310q;

    /* renamed from: r */
    public final String f179311r;

    /* renamed from: s */
    public volatile int f179312s = -1;

    /* renamed from: t */
    public volatile String f179313t = null;

    /* renamed from: u */
    public volatile String f179314u = null;

    public i0(int i16, int i17, String str, boolean z16, boolean z17, String str2, int i18, boolean z18, boolean z19, byte[] bArr, String str3, String str4, long j16, String str5, int i19, int i26, int i27) {
        this.f179294a = c0.c(i16, i17);
        this.f179297d = i16;
        this.f179298e = i17;
        this.f179306m = str;
        this.f179307n = z16;
        this.f179308o = z17;
        this.f179309p = str2;
        this.f179299f = i18;
        this.f179310q = bArr;
        this.f179311r = str3;
        this.f179295b = z18;
        this.f179296c = z19;
        this.f179301h = str4;
        this.f179300g = j16;
        this.f179302i = str5;
        this.f179303j = i19;
        this.f179304k = i26;
        this.f179305l = i27;
    }

    public static boolean c(String str, String str2) throws Exception {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.x()) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "inFile(%s) not exists", str);
            return false;
        }
        z7 z7VarA = z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.e(z2VarO.f199953b);
        }
        byte[] bArrC = rj.y.c(up4.a.g(str));
        if (!x8.M0(bArrC)) {
            return up4.a.i(str2, bArrC);
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "uncompressed bytes empty", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 745
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.i0.e(com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.i0.a():java.lang.String");
    }

    public final String b() {
        int i16 = this.f179312s;
        if (i16 == 1) {
            return "state_decrypt";
        }
        if (i16 == 2) {
            return "state_decompress";
        }
        if (i16 == 4) {
            return "state_check_sum";
        }
        if (i16 == 8) {
            return "state_file_invalid";
        }
        if (i16 == 16) {
            return "state_file_valid";
        }
        if (i16 == 32) {
            return "state_pre_verify_check_sum";
        }
        return this.f179312s + "";
    }

    public final boolean d(String str, String str2, String str3) throws Throwable {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.x()) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "inFile(%s) not exists", str);
            return false;
        }
        r6 r6Var2 = new r6(z7.a(str2));
        r6Var2.r().H();
        r6Var2.l();
        byte[] bArrG = up4.a.g(str);
        boolean zM0 = x8.M0(bArrG);
        long j16 = this.f179300g;
        if (zM0) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "read bytes empty", null);
            e0.a(j16, 56L);
            e0.a(j16, 45L);
            e0.a(j16, 18L);
            return false;
        }
        byte[] bArrAesDecrypt = MMProtocalJni.aesDecrypt(bArrG, str3.getBytes());
        if (x8.M0(bArrAesDecrypt)) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "decrypted bytes empty", null);
            e0.a(j16, 55L);
            e0.a(j16, 45L);
            e0.a(j16, 18L);
            return false;
        }
        boolean zI = up4.a.i(str2, bArrAesDecrypt);
        if (!zI) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.FileDecryptPerformer", "decrypt write bytes fail", null);
            e0.a(j16, 57L);
            e0.a(j16, 45L);
            e0.a(j16, 18L);
        }
        return zI;
    }
}
