package com.tencent.mm.plugin.appbrand.appcache;

import android.content.Context;
import android.os.Looper;
import android.os.StatFs;
import com.tencent.mm.autogen.events.WxaPkgCDNDownloaderEventEvent;
import com.tencent.mm.plugin.appbrand.qf;
import com.tencent.mm.plugin.appbrand.vb;
import dl.f30;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;

/* loaded from: classes8.dex */
public final class j8 extends com.tencent.mm.pluginsdk.res.downloader.model.x {

    /* renamed from: i */
    public String f71216i;

    /* renamed from: m */
    public final n5 f71217m;

    static {
        new f0();
        new r6();
    }

    public j8(k11.b bVar) {
        x4 x4Var;
        super(bVar);
        this.f71216i = null;
        Iterator it = ((zq.e) ((zq.c) zq.g.f(o5.class)).all()).iterator();
        while (true) {
            if (!it.hasNext()) {
                x4Var = null;
                break;
            } else if (((o5) ((zq.q) it.next()).get()) != null) {
                x4Var = y4.b(bVar) ? new x4(bVar, null) : null;
                if (x4Var != null) {
                    break;
                }
            }
        }
        this.f71217m = x4Var != null ? x4Var : null;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x, com.tencent.mm.pluginsdk.res.downloader.model.i
    public String a() {
        return this.f71216i;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x, com.tencent.mm.pluginsdk.res.downloader.model.i
    public boolean b(long j16) {
        com.tencent.mm.vfs.r6 r6VarR = new com.tencent.mm.vfs.r6(e()).r();
        if (r6VarR == null) {
            return true;
        }
        StatFs statFs = new StatFs(r6VarR.o());
        long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        return availableBlocksLong < 0 || availableBlocksLong > j16;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.m
    public com.tencent.mm.pluginsdk.res.downloader.model.k c() {
        return (k11.b) this.f179389d;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002a A[Catch: Exception -> 0x0061, TryCatch #1 {Exception -> 0x0061, blocks: (B:41:0x0026, B:53:0x005b, B:43:0x002a, B:49:0x004a, B:51:0x0053), top: B:66:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0075 A[RETURN] */
    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.pluginsdk.res.downloader.model.v g(com.tencent.mm.pluginsdk.res.downloader.model.t r11) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.WxaPkgDownloadPerformer"
            r1 = 3
            r2 = 0
            r3 = 0
            com.tencent.mm.pluginsdk.res.downloader.model.k r4 = r10.f179389d     // Catch: java.lang.Exception -> L63
            k11.b r4 = (k11.b) r4     // Catch: java.lang.Exception -> L63
            java.lang.String r5 = r4.f179415c     // Catch: java.lang.Exception -> L63
            com.tencent.mm.vfs.w6.h(r5)     // Catch: java.lang.Exception -> L63
            java.lang.String r5 = r4.f179418f     // Catch: java.lang.Exception -> L63
            r10.f71216i = r5     // Catch: java.lang.Exception -> L63
            com.tencent.mm.plugin.appbrand.appcache.n5 r6 = r10.f71217m
            java.lang.String r7 = "https"
            boolean r5 = r5.startsWith(r7)     // Catch: java.lang.Exception -> L63
            r7 = r6
            com.tencent.mm.plugin.appbrand.appcache.x4 r7 = (com.tencent.mm.plugin.appbrand.appcache.x4) r7     // Catch: java.lang.Exception -> L63
            r7.d(r5)     // Catch: java.lang.Exception -> L63
            com.tencent.mm.pluginsdk.res.downloader.model.v r5 = r10.h()     // Catch: java.lang.Exception -> L63
            if (r5 == 0) goto L2a
            int r7 = r5.f179430g     // Catch: java.lang.Exception -> L61
            if (r7 != r1) goto L5b
        L2a:
            java.lang.String r7 = "onCDNDownloaderFailed key:%s"
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L61
            java.lang.String r4 = r4.f179413a     // Catch: java.lang.Exception -> L61
            r9[r2] = r4     // Catch: java.lang.Exception -> L61
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r9)     // Catch: java.lang.Exception -> L61
            r4 = r6
            com.tencent.mm.plugin.appbrand.appcache.x4 r4 = (com.tencent.mm.plugin.appbrand.appcache.x4) r4     // Catch: java.lang.Exception -> L61
            com.tencent.mm.plugin.appbrand.appcache.w4 r7 = r4.f71647d     // Catch: java.lang.Exception -> L61
            int r7 = r7.ordinal()     // Catch: java.lang.Exception -> L61
            r9 = 2
            if (r7 == r9) goto L48
            r9 = 4
            if (r7 == r9) goto L48
            r7 = 34
            goto L4a
        L48:
            r7 = 33
        L4a:
            r4.a(r7)     // Catch: java.lang.Exception -> L61
            com.tencent.mm.pluginsdk.res.downloader.model.v r11 = super.g(r11)     // Catch: java.lang.Exception -> L61
            if (r11 == 0) goto L5a
            android.os.Bundle r4 = r11.f179433j     // Catch: java.lang.Exception -> L61
            java.lang.String r7 = "RESPONSE_KEY_FALLBACK_USE_SYSTEM_URL_CONNECTION"
            r4.putBoolean(r7, r8)     // Catch: java.lang.Exception -> L61
        L5a:
            r5 = r11
        L5b:
            com.tencent.mm.plugin.appbrand.appcache.x4 r6 = (com.tencent.mm.plugin.appbrand.appcache.x4) r6     // Catch: java.lang.Exception -> L61
            r6.c(r5)     // Catch: java.lang.Exception -> L61
            goto L6c
        L61:
            r11 = move-exception
            goto L65
        L63:
            r11 = move-exception
            r5 = r3
        L65:
            java.lang.String r4 = "perform failed"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r11, r4, r2)
        L6c:
            if (r5 != 0) goto L75
            com.tencent.mm.pluginsdk.res.downloader.model.v r11 = new com.tencent.mm.pluginsdk.res.downloader.model.v
            r0 = -1
            r11.<init>(r10, r3, r0, r1)
            return r11
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.j8.g(com.tencent.mm.pluginsdk.res.downloader.model.t):com.tencent.mm.pluginsdk.res.downloader.model.v");
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.i
    public String getGroupId() {
        return "AppBrandWxaPkgDownloader";
    }

    public final com.tencent.mm.pluginsdk.res.downloader.model.v h() throws InterruptedException {
        String strA;
        com.tencent.mm.pluginsdk.res.downloader.model.v vVar;
        String strA2;
        WxaPkgCDNDownloaderEventEvent wxaPkgCDNDownloaderEventEvent = new WxaPkgCDNDownloaderEventEvent();
        k11.b bVar = (k11.b) this.f179389d;
        f30 f30Var = wxaPkgCDNDownloaderEventEvent.f52346g;
        f30Var.f212784b = bVar;
        f30Var.f212783a = 1;
        wxaPkgCDNDownloaderEventEvent.b(Looper.getMainLooper());
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_weapp_core_pkg_download, 0) == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            if (!((vb) bv4.n0.c(vb.class)).deliveryInstalled()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ((vb) bv4.n0.c(vb.class)).deliveryInstall(new q6(atomicBoolean, countDownLatch));
                countDownLatch.await();
            }
            if (atomicBoolean.get()) {
                k11.b bVar2 = (k11.b) this.f179389d;
                boolean zE = bVar2.e();
                if (zE) {
                    String str = bVar2.f179415c;
                    kotlin.jvm.internal.o.f(str, "getFilePath(...)");
                    String strG = vj0.b.g();
                    kotlin.jvm.internal.o.f(strG, "DATAROOT_MOBILEMEM_WXAPKG(...)");
                    nh5.a.g(null, wk5.i0.w(str, strG, false));
                    String strD = vj0.b.d();
                    String str2 = bVar2.f179415c;
                    kotlin.jvm.internal.o.f(str2, "getFilePath(...)");
                    String strSubstring = str2.substring(vj0.b.g().length());
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    strA = wm5.c.a(strD, strSubstring);
                } else {
                    strA = bVar2.f179415c;
                }
                String strI = com.tencent.mm.vfs.w6.i(strA, true);
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                com.tencent.mm.pluginsdk.res.downloader.model.v[] vVarArr = new com.tencent.mm.pluginsdk.res.downloader.model.v[1];
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strA);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppCoreDownloadPerformer", "start download, urlKey:%s, url:%s, filePath:%s, isForPreDownload:%b", f(), this.f71216i, bVar2.f179415c, Boolean.valueOf(zE));
                qf qfVar = qf.f82656a;
                String str3 = bVar2.f179418f;
                kotlin.jvm.internal.o.f(str3, "getURL(...)");
                String strO = r6Var.o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                long j16 = bVar2.f179421i;
                boolean zE2 = bVar2.e();
                p6 p6Var = new p6(this, strI, bVar2, vVarArr, countDownLatch2, r6Var);
                long jDownload = qf.f82657b.download(str3, strO, j16, zE2);
                synchronized (qf.f82658c) {
                    qf.f82659d.put(Long.valueOf(jDownload), p6Var);
                }
                try {
                    countDownLatch2.await();
                } catch (InterruptedException unused) {
                }
                vVar = vVarArr[0];
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppCoreDownloadPerformer", "perform, syncDownloadGPBundleIfNeed failed", null);
                vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(this, (Exception) null, 0, 3);
                vVar.f179433j.putBoolean("RESPONSE_KEY_USE_WEAPP_CORE", true);
            }
        } else {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            if (!((vb) bv4.n0.c(vb.class)).deliveryInstalled()) {
                CountDownLatch countDownLatch3 = new CountDownLatch(1);
                ((vb) bv4.n0.c(vb.class)).deliveryInstall(new e0(atomicBoolean2, countDownLatch3));
                countDownLatch3.await();
            }
            if (atomicBoolean2.get()) {
                k11.b bVar3 = (k11.b) this.f179389d;
                oh5.l[] lVarArr = new oh5.l[1];
                String property = System.getProperty("http.agent");
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (property == null) {
                    property = "";
                }
                String strA3 = zc1.o0.a(context, property, (zc1.n0) uc.f.a(zc1.n0.class));
                kotlin.jvm.internal.o.f(strA3, "appendUserAgent(...)");
                lVarArr[0] = new oh5.l("User-Agent", strA3);
                ArrayList arrayListD = ph5.c0.d(lVarArr);
                if (bVar3.e()) {
                    String str5 = bVar3.f179415c;
                    kotlin.jvm.internal.o.f(str5, "getFilePath(...)");
                    String strG2 = vj0.b.g();
                    kotlin.jvm.internal.o.f(strG2, "DATAROOT_MOBILEMEM_WXAPKG(...)");
                    nh5.a.g(null, wk5.i0.w(str5, strG2, false));
                    String strD2 = vj0.b.d();
                    String str6 = bVar3.f179415c;
                    kotlin.jvm.internal.o.f(str6, "getFilePath(...)");
                    String strSubstring2 = str6.substring(vj0.b.g().length());
                    kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                    strA2 = wm5.c.a(strD2, strSubstring2);
                } else {
                    strA2 = bVar3.f179415c;
                }
                String strI2 = com.tencent.mm.vfs.w6.i(strA2, true);
                CountDownLatch countDownLatch4 = new CountDownLatch(1);
                com.tencent.mm.pluginsdk.res.downloader.model.v[] vVarArr2 = new com.tencent.mm.pluginsdk.res.downloader.model.v[1];
                String strF = f();
                com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(strA2);
                b0 b0Var = b0.f71066a;
                String str7 = bVar3.f179418f;
                kotlin.jvm.internal.o.f(str7, "getURL(...)");
                UrlRequest urlRequestA = b0Var.a(str7, arrayListD, r6Var2, bVar3.f179421i, new c0(r6Var2, strF, this, strI2, bVar3, vVarArr2, countDownLatch4), new d0(this), bVar3.e());
                try {
                    countDownLatch4.await();
                } catch (InterruptedException unused2) {
                    if (!urlRequestA.isDone()) {
                        urlRequestA.cancel();
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChromiumCronetPerformer", "cronet perform, urlKey %s, await but interrupted", bVar3.f179413a);
                    }
                }
                vVar = vVarArr2[0];
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChromiumCronetPerformer", "perform, syncDownloadGPBundleIfNeed failed", null);
                vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(this, (Exception) null, 0, 3);
                vVar.f179433j.putBoolean("RESPONSE_KEY_USE_CHROMIUM_CRONET", true);
            }
        }
        WxaPkgCDNDownloaderEventEvent wxaPkgCDNDownloaderEventEvent2 = new WxaPkgCDNDownloaderEventEvent();
        f30 f30Var2 = wxaPkgCDNDownloaderEventEvent2.f52346g;
        f30Var2.f212784b = bVar;
        f30Var2.f212785c = vVar;
        f30Var2.f212783a = 2;
        wxaPkgCDNDownloaderEventEvent2.b(Looper.getMainLooper());
        return vVar;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x, com.tencent.mm.pluginsdk.res.downloader.model.i
    public boolean retry() {
        if (vn.p1.a() != 1) {
            return false;
        }
        return super.retry();
    }
}
