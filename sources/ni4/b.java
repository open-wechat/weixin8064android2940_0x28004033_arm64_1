package ni4;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.mm7zip.SevenZipUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.util.Properties;
import kotlin.jvm.internal.o;
import mh4.v0;
import sb0.w1;

/* loaded from: classes6.dex */
public abstract class b implements c {

    /* renamed from: f */
    public static final a f311604f = new a(null);

    /* renamed from: a */
    public final int f311605a;

    /* renamed from: b */
    public final String f311606b;

    /* renamed from: c */
    public final String f311607c;

    /* renamed from: d */
    public final String f311608d;

    /* renamed from: e */
    public final long f311609e;

    public b(int i16, String templatePath, String zipFileName, String assetDir, long j16) {
        o.g(templatePath, "templatePath");
        o.g(zipFileName, "zipFileName");
        o.g(assetDir, "assetDir");
        this.f311605a = i16;
        this.f311606b = templatePath;
        this.f311607c = zipFileName;
        this.f311608d = assetDir;
        this.f311609e = j16;
    }

    @Override // ni4.c
    public void a(String filePath) {
        o.g(filePath, "filePath");
        a aVar = f311604f;
        aVar.d(this.f311609e, 0L, 1L, false);
        String str = this.f311606b;
        int i16 = this.f311605a;
        int iB = aVar.b(str, filePath, i16);
        if (iB == 1) {
            aVar.d(this.f311609e, 1L, 1L, false);
        } else {
            aVar.d(this.f311609e, 2L, 1L, false);
        }
        if (iB <= b()) {
            aVar.d(this.f311609e, 3L, 1L, false);
            return;
        }
        aVar.d(this.f311609e, 4L, 1L, false);
        int i17 = 0;
        while (i17 < 3) {
            s(filePath, l());
            if (aVar.c(l(), i16)) {
                break;
            }
            i17++;
            m2.j("MicroMsg.WebSearch.BaseWebSearchTemplate", "checkResUpdate invalid md5 and delete template folder retryTimes:%s", Integer.valueOf(i17));
        }
        if (aVar.c(l(), i16)) {
            aVar.d(this.f311609e, 6L, 1L, false);
            m2.s("MicroMsg.WebSearch.BaseWebSearchTemplate", "checkResUpdate final update success version %d", Integer.valueOf(iB));
        } else {
            aVar.d(this.f311609e, 5L, 1L, false);
            m2.s("MicroMsg.WebSearch.BaseWebSearchTemplate", "checkResUpdate final md5 is invalid!", null);
        }
    }

    @Override // ni4.c
    public void d(String filePath) {
        o.g(filePath, "filePath");
        s(filePath, l());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0045 A[LOOP:0: B:46:0x0045->B:51:0x0056, LOOP_START, PHI: r4
  0x0045: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:45:0x0043, B:51:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // ni4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r14 = this;
            int r0 = r14.m()
            int r1 = r14.b()
            r2 = 0
            java.lang.String r3 = "MicroMsg.WebSearch.BaseWebSearchTemplate"
            r4 = 0
            r5 = 1
            if (r1 != r5) goto L16
            java.lang.String r0 = "first time init template"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L14:
            r0 = r5
            goto L2c
        L16:
            if (r1 >= r0) goto L2b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r1 = "update template currentVersion %d assetVersion %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
            goto L14
        L2b:
            r0 = r4
        L2c:
            int r1 = r14.f311605a
            ni4.a r6 = ni4.b.f311604f
            if (r0 != 0) goto L42
            java.lang.String r7 = r14.l()
            boolean r7 = r6.c(r7, r1)
            if (r7 != 0) goto L42
            java.lang.String r0 = "check md5 invalid needInitTemplate"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            goto L43
        L42:
            r5 = r0
        L43:
            if (r5 == 0) goto L7f
        L45:
            r0 = 3
            if (r4 >= r0) goto L66
            r14.q()
            java.lang.String r0 = r14.l()
            boolean r0 = r6.c(r0, r1)
            if (r0 == 0) goto L56
            goto L66
        L56:
            int r4 = r4 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r5 = "checkWebSearchTemplate invalid md5 and delete template folder retryTimes:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r0)
            goto L45
        L66:
            java.lang.String r0 = r14.l()
            boolean r0 = r6.c(r0, r1)
            if (r0 != 0) goto L7f
            java.lang.String r0 = "checkWebSearchTemplate final md5 is invalid!"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r2)
            long r7 = r14.f311609e
            r9 = 7
            r11 = 1
            r13 = 0
            r6.d(r7, r9, r11, r13)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ni4.b.g():void");
    }

    @Override // ni4.c
    public String i() {
        return l();
    }

    public int m() {
        String str = "assets:///" + e();
        Properties properties = new Properties();
        try {
            InputStream inputStreamF = w6.F(str);
            try {
                properties.load(inputStreamF);
                ai5.b.a(inputStreamF, null);
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "getAssetH5Version", new Object[0]);
        }
        try {
            String property = properties.getProperty(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1");
            o.f(property, "getProperty(...)");
            return Integer.parseInt(property);
        } catch (Exception unused) {
            return 1;
        }
    }

    public String n() {
        String strH = vj0.b.h();
        o.f(strH, "DATAROOT_PUBLIC_PATH(...)");
        return strH;
    }

    public String o() {
        r6 r6Var = new r6(n(), this.f311606b);
        if (!r6Var.m()) {
            r6Var.H();
        }
        String strO = r6Var.o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public r6 p() {
        String targetFolderPath = l();
        o.g(targetFolderPath, "targetFolderPath");
        return new r6(targetFolderPath, "config.conf");
    }

    public void q() {
        r(l());
    }

    public final void r(String targetFolderPath) {
        o.g(targetFolderPath, "targetFolderPath");
        try {
            byte[] bArrO = w6.O("assets:///" + j(), 0, -1);
            r6 r6Var = new r6(a3.f181960a.getCacheDir(), "websearch/" + this.f311607c);
            if (r6Var.m()) {
                r6Var.l();
            }
            r6 r6VarR = r6Var.r();
            if (r6VarR != null) {
                r6VarR.H();
            }
            w6.S(r6Var.o(), bArrO);
            String strO = r6Var.o();
            o.f(strO, "getAbsolutePath(...)");
            s(strO, targetFolderPath);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "initAssetTemplateToPath", new Object[0]);
        }
    }

    public final void s(String zipFilePath, String targetFolderPath) {
        int iExtract;
        o.g(zipFilePath, "zipFilePath");
        o.g(targetFolderPath, "targetFolderPath");
        if (!w6.k(zipFilePath)) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchTemplate", "zipFile not exist: ".concat(zipFilePath), null);
            return;
        }
        if (w6.k(targetFolderPath)) {
            w6.f(targetFolderPath);
        }
        w6.v(targetFolderPath);
        r6 r6Var = new r6(targetFolderPath, ".nomedia");
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "create nomedia file error", new Object[0]);
            }
        }
        w6.v(targetFolderPath);
        try {
            iExtract = SevenZipUtil.extract(w6.i(zipFilePath, false), w6.i(targetFolderPath, true));
        } catch (Exception e17) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e17, "SevenZipUtil unzip error", new Object[0]);
            iExtract = -1;
        }
        if (iExtract < 0) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchTemplate", "unzip fail, ret = " + iExtract + ", zipFilePath = " + zipFilePath + ", unzipPath = " + targetFolderPath, null);
            return;
        }
        k();
        w1 w1Var = (w1) ((v0) n0.c(v0.class));
        w1Var.getClass();
        m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onTemplateApplyed, 0", null);
        w1Var.Sa();
        w1Var.da();
        m2.j("MicroMsg.WebSearch.BaseWebSearchTemplate", "Unzip Path=%s version=%d", targetFolderPath, Integer.valueOf(b()));
    }
}
