package mx3;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.core.Database;
import gl.p3;
import gx.v1;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class k {

    /* renamed from: b */
    public volatile boolean f307583b;

    /* renamed from: c */
    public final IntentFilter f307584c;

    /* renamed from: d */
    public volatile f f307585d;

    /* renamed from: i */
    public final q3 f307590i;

    /* renamed from: e */
    public final ConcurrentHashMap f307586e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f307587f = new ConcurrentHashMap();

    /* renamed from: g */
    public final ConcurrentHashMap f307588g = new ConcurrentHashMap();

    /* renamed from: h */
    public final com.tencent.mm.plugin.downloader.model.g1 f307589h = new b(this);

    /* renamed from: a */
    public final e f307582a = new e(this, null);

    public k(b bVar) {
        IntentFilter intentFilter = new IntentFilter();
        this.f307584c = intentFilter;
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        this.f307590i = new c(this, Looper.getMainLooper());
    }

    public static /* synthetic */ ConcurrentHashMap a(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ConcurrentHashMap concurrentHashMap = kVar.f307586e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return concurrentHashMap;
    }

    public static /* synthetic */ f b(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        f fVar = kVar.f307585d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return fVar;
    }

    public static /* synthetic */ void c(k kVar, p3 p3Var, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        kVar.u(p3Var, i16, j16);
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public static void d(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        kVar.getClass();
        SnsMethodCalculate.markStartTimeMs("sendInstallMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        q3 q3Var = kVar.f307590i;
        q3Var.removeMessages(10008);
        q3Var.sendEmptyMessageDelayed(10008, 300000L);
        SnsMethodCalculate.markEndTimeMs("sendInstallMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public static k g() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        k kVar = j.f307578a;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return kVar;
    }

    public static boolean l() {
        SnsMethodCalculate.markStartTimeMs("isDisableRegisterInstallReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_disable_register_apk_install_receiver, 0);
            m2.j("MicroMsg.AdDownloadApkMgr", "isDisableRegisterInstallReceiver is " + iSa, null);
            boolean z16 = true;
            if (iSa != 1) {
                z16 = false;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, z16 ? 95 : 96);
            SnsMethodCalculate.markEndTimeMs("isDisableRegisterInstallReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return z16;
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdDownloadApkMgr", "isDisableRegisterInstallReceiver, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isDisableRegisterInstallReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return false;
        }
    }

    public void e(String str, j3 j3Var) {
        SnsMethodCalculate.markStartTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (TextUtils.isEmpty(str) || j3Var == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "addReportInfo, but appid or apkReportInfo is null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 85);
            pw3.d0.a("ad_app_download_exp", "", 7, 1002, "appid=" + str);
            SnsMethodCalculate.markEndTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        m2.j("MicroMsg.AdDownloadApkMgr", "addReportInfo, appid is " + str + ", uxInfo is " + j3Var.f155544f + ", downloadScene is " + j3Var.f155550o + ", clickScene is " + j3Var.f155551p, null);
        this.f307587f.put(str, new i(j3Var.f155542d, j3Var.f155543e, j3Var.f155544f, j3Var.f155545g, j3Var.f155546h, j3Var.f155547i, j3Var.f155548m, j3Var.f155549n, j3Var.f155550o, j3Var.f155551p));
        SnsMethodCalculate.markEndTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public int f(String str) {
        SnsMethodCalculate.markStartTimeMs("getDownloadStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        try {
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
            if (fileDownloadTaskInfoQ != null) {
                if (fileDownloadTaskInfoQ.f91602f == 3 && !TextUtils.isEmpty(fileDownloadTaskInfoQ.f91603g) && w6.k(fileDownloadTaskInfoQ.f91603g)) {
                    SnsMethodCalculate.markEndTimeMs("getDownloadStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
                    return 3;
                }
                int i16 = fileDownloadTaskInfoQ.f91602f;
                if (i16 == 1) {
                    SnsMethodCalculate.markEndTimeMs("getDownloadStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
                    return 1;
                }
                if (i16 == 2) {
                    SnsMethodCalculate.markEndTimeMs("getDownloadStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
                    return 2;
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdDownloadApkMgr", "getDownloadStatus, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("getDownloadStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return 0;
    }

    public i h(long j16) {
        SnsMethodCalculate.markStartTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        if (aVarO0 == null || x8.K0(aVarO0.field_rawAppId)) {
            m2.e("MicroMsg.AdDownloadApkMgr", "getReportInfo, fileDownloadInfo or field_rawAppId is null", null);
            SnsMethodCalculate.markEndTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return null;
        }
        i iVar = (i) this.f307587f.get(aVarO0.field_rawAppId);
        SnsMethodCalculate.markEndTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return iVar;
    }

    public int i(String str) {
        SnsMethodCalculate.markStartTimeMs("getTaskProgress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        long j16 = fileDownloadTaskInfoQ.f91607n;
        int i16 = j16 != 0 ? (int) ((fileDownloadTaskInfoQ.f91606m * 100) / j16) : 0;
        SnsMethodCalculate.markEndTimeMs("getTaskProgress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return i16;
    }

    public boolean j(Context context, String str, String str2, h hVar, String str3) {
        SnsMethodCalculate.markStartTimeMs("installApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (context == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("installApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return false;
        }
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        if (fileDownloadTaskInfoQ == null || fileDownloadTaskInfoQ.f91602f != 3 || TextUtils.isEmpty(fileDownloadTaskInfoQ.f91603g)) {
            if (fileDownloadTaskInfoQ == null) {
                m2.e("MicroMsg.AdDownloadApkMgr", "installApp, downloadtaskinfo==null-3, op=4, appid=" + str, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 79);
                pw3.d0.a("ad_app_download_exp", "", 5, 1001, "appid=" + str);
            } else {
                m2.e("MicroMsg.AdDownloadApkMgr", "installApp, info error and id=" + fileDownloadTaskInfoQ.f91600d + ", appid=" + fileDownloadTaskInfoQ.f91605i + ", status=" + fileDownloadTaskInfoQ.f91602f + ", downloadSize=" + fileDownloadTaskInfoQ.f91606m + ", url=" + fileDownloadTaskInfoQ.f91601e, null);
            }
            SnsMethodCalculate.markEndTimeMs("installApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return false;
        }
        long j16 = fileDownloadTaskInfoQ.f91600d;
        SnsMethodCalculate.markStartTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        u(gVar.f264692d.O0(j16), 4, j16);
        SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        long j17 = fileDownloadTaskInfoQ.f91600d;
        g gVar2 = new g(1);
        SnsMethodCalculate.markStartTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        hs1.g gVar3 = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar3.requireAccountInitialized();
        r(gVar3.f264692d.O0(j17), 4001010, j17, gVar2);
        SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        String str4 = fileDownloadTaskInfoQ.f91601e;
        m70.a.f302915a.a(str4, str3);
        m70.b.a(fileDownloadTaskInfoQ.f91603g, str4);
        n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
        String str5 = fileDownloadTaskInfoQ.f91603g;
        ((m70.c) yVar).getClass();
        com.tencent.mm.pluginsdk.model.app.o1.d(context, str5, null, false);
        p(str2, hVar);
        SnsMethodCalculate.markEndTimeMs("installApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return true;
    }

    public boolean k(String str) {
        SnsMethodCalculate.markStartTimeMs("isApkExist", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        boolean z16 = fileDownloadTaskInfoQ != null && fileDownloadTaskInfoQ.f91602f == 3 && !TextUtils.isEmpty(fileDownloadTaskInfoQ.f91603g) && w6.k(fileDownloadTaskInfoQ.f91603g);
        SnsMethodCalculate.markEndTimeMs("isApkExist", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return z16;
    }

    public boolean m(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("isPkgInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (context == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("isPkgInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return false;
        }
        boolean zB = zc1.b.b(context, str);
        SnsMethodCalculate.markEndTimeMs("isPkgInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return zB;
    }

    public boolean n(String str) {
        SnsMethodCalculate.markStartTimeMs("pauseTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markStartTimeMs("pauseTaskByAppid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        long jO = o(str);
        SnsMethodCalculate.markStartTimeMs("pauseTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        boolean zO = com.tencent.mm.plugin.downloader.model.r0.i().o(jO);
        SnsMethodCalculate.markEndTimeMs("pauseTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("pauseTaskByAppid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("pauseTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return zO;
    }

    public long o(String str) {
        SnsMethodCalculate.markStartTimeMs("queryIdByAppid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        long j16 = fileDownloadTaskInfoQ != null ? fileDownloadTaskInfoQ.f91600d : Database.DictDefaultMatchValue;
        SnsMethodCalculate.markEndTimeMs("queryIdByAppid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return j16;
    }

    public final void p(String str, h hVar) {
        SnsMethodCalculate.markStartTimeMs("registerInstallCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (hVar != null) {
            if (l()) {
                m2.s("MicroMsg.AdDownloadApkMgr", "registerInstallCallback, but disable register installReceiver", null);
            } else {
                this.f307586e.put(str, hVar);
                m2.s("MicroMsg.AdDownloadApkMgr", "register package receiver", null);
                if (!this.f307583b) {
                    try {
                        a3.f181960a.registerReceiver(this.f307582a, this.f307584c);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AdDownloadApkMgr", "register package receiver, exp=" + e16.toString(), null);
                    }
                }
                this.f307583b = true;
            }
            SnsMethodCalculate.markStartTimeMs("sendInstallMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            q3 q3Var = this.f307590i;
            q3Var.removeMessages(10008);
            q3Var.sendEmptyMessageDelayed(10008, 300000L);
            SnsMethodCalculate.markEndTimeMs("sendInstallMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        }
        SnsMethodCalculate.markEndTimeMs("registerInstallCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public void q(int i16, String str, g gVar) {
        String str2;
        String str3;
        int iCurrentTimeMillis;
        int i17;
        String str4;
        SnsMethodCalculate.markStartTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        hs1.g gVar2 = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar2.requireAccountInitialized();
        if (gVar2.f264692d.G0(str) == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "fileDownloadInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        i iVar = (i) this.f307587f.get(str);
        if (iVar == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "reportInfo is null, appid = " + str, null);
            SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        String str5 = iVar.f307561f;
        String str6 = iVar.f307562g;
        int i18 = iVar.f307563h;
        String str7 = iVar.f307564i;
        SnsMethodCalculate.markStartTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        String str8 = iVar.f307559d;
        String strA = iVar.a();
        String str9 = iVar.f307565m;
        int i19 = iVar.f307566n;
        int i26 = iVar.f307567o;
        SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        if (i16 != 4001011) {
            str2 = "reportConversionDownloadInfo";
            str4 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr";
        } else {
            if (gVar != null) {
                SnsMethodCalculate.markStartTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                SnsMethodCalculate.markEndTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                str2 = "reportConversionDownloadInfo";
                str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr";
                iCurrentTimeMillis = (int) (System.currentTimeMillis() - iVar.f307569q);
                SnsMethodCalculate.markStartTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                SnsMethodCalculate.markEndTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                i17 = gVar.f307528a;
            } else {
                str2 = "reportConversionDownloadInfo";
                str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr";
                iCurrentTimeMillis = 0;
                i17 = 0;
            }
            ArrayList arrayList = nr3.z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportInstallComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            try {
                pw3.e eVar = new pw3.e();
                eVar.m(4001011);
                eVar.o(str5);
                eVar.f(str6);
                eVar.l(i18);
                eVar.c(str7);
                eVar.p(str8);
                eVar.n(strA);
                eVar.q(str9);
                eVar.k(i26);
                eVar.e(i19);
                eVar.b(i17);
                eVar.g(iCurrentTimeMillis);
                bv3.t0.a(eVar.a());
            } catch (Throwable th6) {
                m2.e("AdConversionOnlineReportHelper", "reportInstallComplete, exp is " + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("reportInstallComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            str4 = str3;
        }
        SnsMethodCalculate.markEndTimeMs(str2, str4);
    }

    public void r(p3 p3Var, int i16, long j16, g gVar) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (p3Var == null || x8.K0(p3Var.field_rawAppId)) {
            m2.e("MicroMsg.AdDownloadApkMgr", "fileDownloadInfo or field_rawAppId is null", null);
            SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        i iVar = (i) this.f307587f.get(p3Var.field_rawAppId);
        if (iVar == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "reportInfo is null, appid = " + p3Var.field_rawAppId, null);
            SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markStartTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        String strA = iVar.a();
        SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        String str = iVar.f307561f;
        String str2 = iVar.f307559d;
        String str3 = iVar.f307562g;
        int i18 = iVar.f307563h;
        String str4 = iVar.f307564i;
        String str5 = iVar.f307565m;
        int i19 = iVar.f307566n;
        int i26 = iVar.f307567o;
        switch (i16) {
            case 4001001:
                ArrayList arrayList = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportStartDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar = new pw3.e();
                    eVar.m(4001001);
                    eVar.o(str);
                    eVar.f(str3);
                    eVar.l(i18);
                    eVar.c(str4);
                    eVar.p(str2);
                    eVar.n(strA);
                    eVar.q(str5);
                    eVar.k(i26);
                    eVar.e(i19);
                    bv3.t0.a(eVar.a());
                } catch (Throwable th6) {
                    m2.e("AdConversionOnlineReportHelper", "reportStartDownload, exp is " + th6.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportStartDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
            case 4001004:
                ArrayList arrayList2 = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportPauseDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar2 = new pw3.e();
                    eVar2.m(4001004);
                    eVar2.o(str);
                    eVar2.f(str3);
                    eVar2.l(i18);
                    eVar2.c(str4);
                    eVar2.p(str2);
                    eVar2.n(strA);
                    eVar2.q(str5);
                    eVar2.k(i26);
                    eVar2.e(i19);
                    eVar2.b(0);
                    SnsMethodCalculate.markStartTimeMs("setActCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                    eVar2.f331419n = 0;
                    SnsMethodCalculate.markEndTimeMs("setActCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                    bv3.t0.a(eVar2.a());
                } catch (Throwable th7) {
                    m2.e("AdConversionOnlineReportHelper", "reportPauseDownload, exp is " + th7.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportPauseDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
            case 4001005:
                ArrayList arrayList3 = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportResumeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar3 = new pw3.e();
                    eVar3.m(4001005);
                    eVar3.o(str);
                    eVar3.f(str3);
                    eVar3.l(i18);
                    eVar3.c(str4);
                    eVar3.p(str2);
                    eVar3.n(strA);
                    eVar3.q(str5);
                    eVar3.k(i26);
                    eVar3.e(i19);
                    eVar3.b(0);
                    SnsMethodCalculate.markStartTimeMs("setActCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                    eVar3.f331419n = 0;
                    SnsMethodCalculate.markEndTimeMs("setActCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                    bv3.t0.a(eVar3.a());
                } catch (Throwable th8) {
                    m2.e("AdConversionOnlineReportHelper", "reportResumeDownload, exp is " + th8.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportResumeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
            case 4001006:
                ArrayList arrayList4 = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportDownloadFailed", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar4 = new pw3.e();
                    eVar4.m(4001006);
                    eVar4.o(str);
                    eVar4.f(str3);
                    eVar4.l(i18);
                    eVar4.c(str4);
                    eVar4.p(str2);
                    eVar4.n(strA);
                    eVar4.q(str5);
                    eVar4.k(i26);
                    eVar4.e(i19);
                    bv3.t0.a(eVar4.a());
                } catch (Throwable th9) {
                    m2.e("AdConversionOnlineReportHelper", "reportDownloadFailed, exp is " + th9.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportDownloadFailed", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
            case 4001009:
                ArrayList arrayList5 = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportDownloadComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar5 = new pw3.e();
                    eVar5.m(4001009);
                    eVar5.o(str);
                    eVar5.f(str3);
                    eVar5.l(i18);
                    eVar5.c(str4);
                    eVar5.p(str2);
                    eVar5.n(strA);
                    eVar5.q(str5);
                    eVar5.k(i26);
                    eVar5.e(i19);
                    bv3.t0.a(eVar5.a());
                } catch (Throwable th10) {
                    m2.e("AdConversionOnlineReportHelper", "reportDownloadComplete, exp is " + th10.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportDownloadComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
            case 4001010:
                if (gVar != null) {
                    SnsMethodCalculate.markStartTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                    SnsMethodCalculate.markEndTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
                    i17 = gVar.f307528a;
                } else {
                    i17 = 0;
                }
                iVar.f307569q = System.currentTimeMillis();
                ArrayList arrayList6 = nr3.z.f313933a;
                SnsMethodCalculate.markStartTimeMs("reportInstallStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                try {
                    pw3.e eVar6 = new pw3.e();
                    eVar6.m(4001010);
                    eVar6.o(str);
                    eVar6.f(str3);
                    eVar6.l(i18);
                    eVar6.c(str4);
                    eVar6.p(str2);
                    eVar6.n(strA);
                    eVar6.q(str5);
                    eVar6.k(i26);
                    eVar6.e(i19);
                    eVar6.b(i17);
                    bv3.t0.a(eVar6.a());
                } catch (Throwable th11) {
                    m2.e("AdConversionOnlineReportHelper", "reportInstallStart, exp is " + th11.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportInstallStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                break;
        }
        SnsMethodCalculate.markEndTimeMs("reportConversionDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public void s(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (x8.K0(str)) {
            m2.e("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, appId is null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 86);
            SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarG0 = gVar.f264692d.G0(str);
        if (aVarG0 == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, downloadinfo==null-2, appId=" + str + ", op=" + i16, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1958, 78);
            g0Var.y(1958, 87);
            pw3.d0.a("ad_app_download_exp", "", 2, i16, "appId=" + str);
            SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        if (i16 == 2 && aVarG0.field_downloaderType == 2) {
            String str2 = aVarG0.field_downloadUrl;
            SnsMethodCalculate.markStartTimeMs("deleteTempApkFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            m2.j("MicroMsg.AdDownloadApkMgr", "deleteTempApkFile, url is " + str2, null);
            if (x8.K0(str2)) {
                SnsMethodCalculate.markEndTimeMs("deleteTempApkFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            } else {
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                com.tencent.mm.plugin.downloader.model.r0.i().f(str2);
                SnsMethodCalculate.markEndTimeMs("deleteTempApkFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            }
        }
        t(i16, str, aVarG0.field_packageName, aVarG0.field_md5, aVarG0.field_downloadUrl);
        SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public void t(int i16, String str, String str2, String str3, String str4) {
        String string;
        int i17;
        String strReplaceAll = str2;
        SnsMethodCalculate.markStartTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        System.currentTimeMillis();
        i iVar = (i) this.f307587f.get(str);
        String str5 = "";
        if (iVar == null) {
            m2.e("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, reportInfo is null, appid=" + str + ", op=" + i16 + ", pkg=" + strReplaceAll, null);
            if (i16 == 9) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 75);
                pw3.d0.a("ad_app_download_exp", "", 3, i16, "appId=" + str);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 76);
                pw3.d0.a("ad_app_download_exp", "", 4, i16, "appId=" + str);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            strReplaceAll = strReplaceAll.replaceAll("\\.", "_");
        }
        if (iVar == null) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            SnsMethodCalculate.markStartTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
            SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
            sb6.append(iVar.f307559d);
            sb6.append(".");
            sb6.append(iVar.a());
            sb6.append(".");
            sb6.append(strReplaceAll);
            sb6.append(".0.20.0");
            string = sb6.toString();
        }
        if (iVar != null && (i17 = iVar.f307568p) != 0) {
            string = string + "." + i17;
            m2.j("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, op=" + i16 + ", downloadScene=" + iVar.f307567o + ", autoDownload=" + iVar.f307566n + ", clickScene=" + i17, null);
        } else if (iVar == null) {
            m2.s("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo but reportInfo is null", null);
        } else {
            m2.s("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, reportInfo is not null but clickScene is " + iVar.f307568p, null);
        }
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = str4;
        objArr[3] = string;
        objArr[4] = Long.valueOf(System.currentTimeMillis() / 1000);
        if (iVar != null) {
            SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
            SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
            str5 = iVar.f307561f;
        }
        objArr[5] = str5;
        SnsMethodCalculate.markStartTimeMs("getReportString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        StringBuilder sb7 = new StringBuilder();
        for (int i18 = 0; i18 < 6; i18++) {
            sb7.append(String.valueOf(objArr[i18]));
            if (i18 != 5) {
                sb7.append(',');
            }
        }
        String string2 = sb7.toString();
        SnsMethodCalculate.markEndTimeMs("getReportString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        m2.j("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo %d  %s", 14542, string2);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.e(14542, string2, true, false);
        int i19 = -1;
        String str6 = "appId=" + str + "|op=" + i16 + "|exprValue=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_enable_apk_clickid_inject_android, -1);
        if (iVar != null) {
            str6 = str6 + "|traceId=" + iVar.a() + "|downloadScene=" + iVar.f307567o + "|autoDownload=" + iVar.f307566n + "|clickScene=" + iVar.f307568p;
        }
        pw3.d0.a("ad_app_download_op_report", "0", 0, i16, str6);
        SnsMethodCalculate.markStartTimeMs("report14542ForIdkey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        switch (i16) {
            case 1:
                i19 = 65;
                break;
            case 2:
                i19 = 66;
                break;
            case 3:
                i19 = 67;
                break;
            case 4:
                i19 = 68;
                break;
            case 5:
                i19 = 69;
                break;
            case 6:
                i19 = 70;
                break;
            case 7:
                i19 = 71;
                break;
            case 8:
                i19 = 72;
                break;
            case 9:
                i19 = 73;
                break;
        }
        if (i19 > 0) {
            g0Var.y(1958, i19);
        }
        SnsMethodCalculate.markEndTimeMs("report14542ForIdkey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public final void u(p3 p3Var, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (p3Var != null) {
            s(i16, p3Var.field_rawAppId);
            SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return;
        }
        m2.e("MicroMsg.AdDownloadApkMgr", "reportDownloadInfo, downloadinfo==null-1, op=" + i16 + ", id=" + j16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 77);
        StringBuilder sb6 = new StringBuilder("id=");
        sb6.append(j16);
        pw3.d0.a("ad_app_download_exp", "", 1, i16, sb6.toString());
        SnsMethodCalculate.markEndTimeMs("reportDownloadInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }

    public boolean v(String str, f fVar, String str2, boolean z16, h hVar, j3 j3Var) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("resumeTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(this.f307589h);
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        if (fileDownloadTaskInfoQ == null) {
            m2.s("MicroMsg.AdDownloadApkMgr", "resumeTask, downloadtaskinfo==null-4 and appid is " + str, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 84);
            pw3.d0.a("ad_app_download_exp", "", 6, 1000, "appid=" + str);
            SnsMethodCalculate.markEndTimeMs("resumeTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            return false;
        }
        if (fVar != null) {
            this.f307585d = fVar;
        }
        this.f307587f.put(str, new i(j3Var.f155542d, j3Var.f155543e, j3Var.f155544f, j3Var.f155545g, j3Var.f155546h, j3Var.f155547i, j3Var.f155548m, j3Var.f155549n, j3Var.f155550o, j3Var.f155551p));
        if (hVar != null) {
            str3 = "MicroMsg.AdDownloadApkMgr";
            m2.j(str3, "resumeTask, autoInstall is " + z16 + ", packageName is " + str2, null);
            if (z16 && !x8.K0(str2)) {
                p(str2, hVar);
            }
        } else {
            str3 = "MicroMsg.AdDownloadApkMgr";
        }
        m2.j(str3, "resumeTask, id is " + fileDownloadTaskInfoQ.f91600d + ", appid is " + str, null);
        m70.a.f302915a.a(fileDownloadTaskInfoQ.f91601e, j3Var.f155543e);
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        boolean zW = com.tencent.mm.plugin.downloader.model.r0.i().w(fileDownloadTaskInfoQ.f91600d);
        SnsMethodCalculate.markEndTimeMs("resumeTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return zW;
    }

    public long w(String str, String str2, String str3, String str4, String str5, String str6, boolean z16, h hVar, f fVar, boolean z17, j3 j3Var) {
        long jAa;
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (z17) {
            com.tencent.mm.plugin.downloader_app.model.a aVar = new com.tencent.mm.plugin.downloader_app.model.a();
            aVar.f91871a = str5;
            aVar.f91874d = str2;
            aVar.f91875e = str;
            aVar.f91876f = str3;
            aVar.f91878h = str4;
            aVar.f91873c = str6;
            aVar.f91879i = 1;
            aVar.f91883m = z16;
            aVar.f91881k = 5101;
            jAa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).aa(aVar, new d(this));
        } else {
            com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
            t0Var.f91793g = str;
            t0Var.f91810x = str;
            t0Var.f91794h = str3;
            t0Var.f91791e = str4;
            t0Var.f91787a = str5;
            t0Var.f91790d = str6;
            t0Var.f91795i = z16;
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jAa = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        m2.j("MicroMsg.AdDownloadApkMgr", "startDownload, id is " + jAa + ", appid is " + str + ", wxAppId is " + str2 + ", pkg is " + str3 + ", fileName is " + str6 + ", downloadUrl is " + str5, null);
        if (fVar != null) {
            this.f307585d = fVar;
        }
        if (z16) {
            p(str3, hVar);
        }
        if (!x8.K0(str)) {
            this.f307588g.put(str, Long.valueOf(jAa));
        }
        m70.a.f302915a.a(str5, j3Var.f155543e);
        long j16 = jAa;
        this.f307587f.put(str, new i(j3Var.f155542d, j3Var.f155543e, j3Var.f155544f, j3Var.f155545g, j3Var.f155546h, j3Var.f155547i, j3Var.f155548m, j3Var.f155549n, j3Var.f155550o, j3Var.f155551p));
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(this.f307589h);
        SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        return j16;
    }

    public void x(String str, f fVar) {
        SnsMethodCalculate.markStartTimeMs("stopTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (fVar != null) {
            this.f307585d = fVar;
        }
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(this.f307589h);
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        if (fileDownloadTaskInfoQ != null) {
            long j16 = fileDownloadTaskInfoQ.f91600d;
            SnsMethodCalculate.markStartTimeMs("stopTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.r0.i().t(j16);
            SnsMethodCalculate.markEndTimeMs("stopTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        }
        SnsMethodCalculate.markEndTimeMs("stopTask", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
    }
}
