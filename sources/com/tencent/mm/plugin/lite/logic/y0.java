package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.DownloadAction;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public enum y0 {
    INSTANCE;


    /* renamed from: d */
    public final Map f135443d = new ConcurrentHashMap();

    /* renamed from: e */
    public final Map f135444e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Map f135445f = new ConcurrentHashMap();

    y0() {
        s0 s0Var = new s0(this);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(s0Var);
    }

    public static int h(String str, String str2) {
        return w6.R(str, str2);
    }

    public final void a(String str, int i16, hj1.c cVar) throws IOException {
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (i16 > 0) {
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                byte[] bArr = new byte[i16];
                w6.E(z7VarA, a3.f199467a.o(z7VarA, z2VarO)).read(bArr);
                w6.L(str, false).write(WxSmCryptoUtil.getInstance().sm4GcmDecrypt(bArr, cVar.f262074c, cVar.f262073b, cVar.f262075d, cVar.f262076e));
            }
        }
    }

    public void b(hj1.q qVar, String str, c2 c2Var, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "startDownloadLiteApp appId: %s, url: %s", qVar.f262088a, qVar.f262091d);
        ((rd5.t0) rd5.t0.f344539d).h(new t0(this, liteAppReporter, qVar, hVar, str, c2Var), "liteAppDownload");
    }

    public void c(hj1.q qVar, String str, c2 c2Var, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.f fVar) {
        com.tencent.mm.plugin.lite.w.initLib();
        LiteAppReporter liteAppReporter2 = liteAppReporter == null ? LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(LiteAppCenter.LITE_APP_BASE_LIB) : liteAppReporter;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 93L, 1L);
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        String str2 = qVar.f262091d;
        t0Var.f91787a = str2;
        t0Var.f91790d = qVar.f262092e;
        t0Var.f91792f = 2;
        t0Var.f91796j = false;
        t0Var.B = false;
        Map map = this.f135444e;
        if (((ConcurrentHashMap) map).containsKey(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", qVar.f262091d + " is downloading", null);
            return;
        }
        if (liteAppReporter2 != null) {
            liteAppReporter2.logDownload(DownloadAction.DOWNLOAD_BASE_LIBRARY, qVar.f262102o);
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        long jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        x0 x0Var = new x0(this, "downloadLiteAppBaselib", qVar, str, liteAppReporter2, null, fVar);
        x0Var.f135433f = c2Var;
        ((ConcurrentHashMap) this.f135443d).put(Long.valueOf(jB), x0Var);
        ((ConcurrentHashMap) map).put(qVar.f262091d, x0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x019d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(hj1.q r21, java.lang.String r22, com.tencent.liteapp.gen.LiteAppReporter r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.y0.d(hj1.q, java.lang.String, com.tencent.liteapp.gen.LiteAppReporter):java.lang.String");
    }

    public void e(x0 x0Var) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppDownloadPkg", "onDownloadFail. appId:%s", x0Var.f135429b.f262088a);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.e(20752, "0", true, true);
        g0Var.B(1293L, 95L, 1L);
        Map map = this.f135444e;
        hj1.q qVar = x0Var.f135429b;
        if (((ConcurrentHashMap) map).containsKey(qVar.f262091d)) {
            ((ConcurrentHashMap) map).remove(qVar.f262091d);
        }
        Map map2 = this.f135445f;
        if (((ConcurrentHashMap) map2).containsKey(qVar.f262091d)) {
            ((ConcurrentHashMap) map2).remove(qVar.f262091d);
        }
        com.tencent.mm.plugin.lite.api.h hVar = x0Var.f135430c;
        if (hVar != null) {
            hVar.fail(qVar.f262088a, 5);
        } else {
            com.tencent.mm.plugin.lite.api.f fVar = x0Var.f135431d;
            if (fVar != null) {
                fVar.a(5);
            }
        }
        LiteAppReporter liteAppReporter = x0Var.f135435h;
        if (liteAppReporter != null) {
            liteAppReporter.logDownload(x0Var.f135428a.equals("downloadLiteAppPkg") ? DownloadAction.DOWNLOAD_PACKAGE_FAILED : DownloadAction.DOWNLOAD_BASE_LIBRARY_FAILED, qVar.f262102o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:389:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(com.tencent.mm.plugin.lite.logic.x0 r38, java.lang.String r39, java.lang.String r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.y0.g(com.tencent.mm.plugin.lite.logic.x0, java.lang.String, java.lang.String):void");
    }
}
