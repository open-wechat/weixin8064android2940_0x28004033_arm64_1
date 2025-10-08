package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.DownloadAction;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f135418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f135420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f135421g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135422h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f135423i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z0 f135424m;

    public w1(z0 z0Var, c2 c2Var, com.tencent.mm.plugin.lite.api.h hVar, boolean z16, String str, LiteAppReporter liteAppReporter, long j16) {
        this.f135424m = z0Var;
        this.f135418d = c2Var;
        this.f135419e = hVar;
        this.f135420f = z16;
        this.f135421g = str;
        this.f135422h = liteAppReporter;
        this.f135423i = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.lite.api.h hVar = this.f135418d.f135298c;
        com.tencent.mm.plugin.lite.api.h hVar2 = this.f135419e;
        if (hVar != hVar2 || hVar2 == null) {
            return;
        }
        if (!this.f135420f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkDownloadTimeout, appId:%s syncCheckUpdate:false", this.f135421g);
            this.f135419e.fail(this.f135421g, 10);
            LiteAppReporter liteAppReporter = this.f135422h;
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.ASYNC_UPDATE_PACKAGE_TIMEOUT);
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = this.f135424m.x(this.f135421g, null);
        Object[] objArr = new Object[2];
        objArr[0] = this.f135421g;
        objArr[1] = Integer.valueOf(wxaLiteAppInfoX == null ? 0 : 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkDownloadTimeout, appId:%s info:%d", objArr);
        if (wxaLiteAppInfoX != null) {
            this.f135419e.success(wxaLiteAppInfoX, 10);
        } else {
            if (!this.f135424m.G(this.f135421g) || !qy1.d.g().l("clicfg_enable_pay_lite_app_backup_download_android", false, true, true)) {
                this.f135419e.fail(this.f135421g, 10);
                return;
            }
            String strL = w4.l(a3.f181960a);
            hj1.q qVar = (hj1.q) ((ConcurrentHashMap) this.f135424m.f135465l).get(this.f135421g);
            ((ConcurrentHashMap) this.f135424m.f135465l).remove(this.f135421g);
            LiteAppReporter liteAppReporter2 = this.f135422h;
            if (liteAppReporter2 != null) {
                liteAppReporter2.logDownload(DownloadAction.LITE_APP_PACKAGE_DOWNLOAD_TIMEOUT_NET_INFO, strL, qVar != null ? 1L : 2L);
            }
            z0 z0Var = this.f135424m;
            final LiteAppReporter liteAppReporter3 = this.f135422h;
            z0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.lite.logic.z0$$b
                /* JADX WARN: Not initialized variable reg: 5, insn: 0x0087: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:22:0x0087 */
                /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        r13 = this;
                        com.tencent.liteapp.gen.LiteAppReporter r0 = r1
                        java.lang.String r1 = "MicroMsg.LiteApp.LiteAppLogic"
                        r2 = 0
                        long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
                        java.net.URL r5 = new java.net.URL     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
                        java.lang.String r6 = "https://qq.com"
                        r5.<init>(r6)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
                        java.net.URLConnection r5 = r5.openConnection()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
                        java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
                        r5.connect()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        long r8 = r6 - r3
                        java.lang.String r2 = "reportNetworkLatency, response code: %s, start: %d, end: %d latency: %d"
                        r10 = 4
                        java.lang.Object[] r10 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        int r11 = r5.getResponseCode()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r12 = 0
                        r10[r12] = r11     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r4 = 1
                        r10[r4] = r3     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r4 = 2
                        r10[r4] = r3     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.Long r3 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r4 = 3
                        r10[r4] = r3     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r10)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        if (r0 == 0) goto L63
                        com.tencent.liteapp.gen.DownloadAction r2 = com.tencent.liteapp.gen.DownloadAction.LITE_APP_PACKAGE_NETWORK_LATENCY     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r3.<init>()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        int r4 = r5.getResponseCode()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r3.append(r4)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.String r4 = ""
                        r3.append(r4)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        r0.logDownload(r2, r3, r8)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                    L63:
                        r5.disconnect()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L86
                        goto L82
                    L67:
                        r2 = move-exception
                        goto L6e
                    L69:
                        r0 = move-exception
                        goto L88
                    L6b:
                        r3 = move-exception
                        r5 = r2
                        r2 = r3
                    L6e:
                        java.lang.String r3 = "reportNetworkLatency, exception: %s"
                        java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L86
                        com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r2)     // Catch: java.lang.Throwable -> L86
                        if (r0 == 0) goto L80
                        com.tencent.liteapp.gen.DownloadAction r1 = com.tencent.liteapp.gen.DownloadAction.LITE_APP_PACKAGE_NETWORK_LATENCY     // Catch: java.lang.Throwable -> L86
                        java.lang.String r2 = "fail"
                        r0.logDownload(r1, r2)     // Catch: java.lang.Throwable -> L86
                    L80:
                        if (r5 == 0) goto L85
                    L82:
                        r5.disconnect()
                    L85:
                        return
                    L86:
                        r0 = move-exception
                        r2 = r5
                    L88:
                        if (r2 == 0) goto L8d
                        r2.disconnect()
                    L8d:
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.z0$$b.run():void");
                }
            });
            if (qVar != null && qVar.f262109v) {
                y0 y0Var = y0.INSTANCE;
                String str = qVar.f262091d;
                y0Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "removeDownloadTask, cdnUrl: %s", str);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) y0Var.f135445f;
                if (concurrentHashMap.containsKey(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "removeDownloadTask, taskId: %d", concurrentHashMap.get(str));
                    Long l16 = (Long) concurrentHashMap.get(str);
                    ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.r0.i().t(l16.longValue());
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) y0Var.f135443d;
                    hj1.q qVar2 = ((x0) concurrentHashMap2.get(l16)).f135429b;
                    ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) y0Var.f135444e;
                    if (concurrentHashMap3.containsKey(qVar2.f262091d)) {
                        concurrentHashMap3.remove(qVar2.f262091d);
                    }
                    if (concurrentHashMap2.containsKey(l16)) {
                        concurrentHashMap2.remove(l16);
                    }
                    concurrentHashMap.remove(str);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "removeDownloadTask, success", null);
                }
                this.f135418d.f135296a = System.currentTimeMillis();
                c2 c2Var = this.f135418d;
                long j16 = c2Var.f135296a;
                c2Var.f135297b = j16;
                c2Var.f135300e = j16;
                c2Var.f135301f = j16;
                hj1.o oVar = qVar.f262106s;
                qVar.f262091d = oVar.f262085c;
                qVar.f262092e = oVar.f262084b;
                qVar.f262095h = oVar.f262086d;
                qVar.f262105r = oVar.f262083a;
                qVar.f262104q = oVar.f262087e;
                qVar.f262108u = true;
                y0Var.b(qVar, "release", c2Var, this.f135422h, this.f135424m.f135456c);
                this.f135424m.i(this.f135421g, true, this.f135418d, this.f135423i, this.f135422h, this.f135419e);
                return;
            }
        }
        LiteAppReporter liteAppReporter4 = this.f135422h;
        if (liteAppReporter4 != null) {
            liteAppReporter4.logStart(StartAction.SYNC_UPDATE_PACKAGE_TIMEOUT);
        }
    }
}
