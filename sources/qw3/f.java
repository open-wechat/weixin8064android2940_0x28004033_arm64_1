package qw3;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import bv3.t0;
import bv4.n0;
import com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import java.util.HashMap;
import nr3.z;
import pw3.d0;
import pw3.l0;

/* loaded from: classes4.dex */
public class f extends ApkInstalledWatcher {

    /* renamed from: a */
    public final /* synthetic */ h f340684a;

    public f(h hVar, e eVar) {
        this.f340684a = hVar;
    }

    @Override // com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher
    public boolean a(Context context, String str) {
        i iVar;
        SnsMethodCalculate.markStartTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$DefaultInstalledWatcher");
        h hVar = this.f340684a;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("removeTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("removeTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            iVar = null;
        } else {
            synchronized (hVar.f340690c) {
                try {
                    iVar = (i) ((HashMap) hVar.f340690c).remove(str);
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("removeTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
                    throw th6;
                }
            }
            SnsMethodCalculate.markEndTimeMs("removeTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        if (iVar == null) {
            m2.j("ApkInstalledWatcherManager", "onAppInstalled is called, but the pkg is not existed!", null);
            SnsMethodCalculate.markEndTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$DefaultInstalledWatcher");
            return false;
        }
        String str2 = "apkPackage=" + iVar.f340692a + "|op=5|exprValue=" + ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_enable_apk_clickid_inject_android, -1);
        SnsInfo snsInfo = iVar.f340698g;
        if (snsInfo != null) {
            str2 = str2 + "|aid" + snsInfo.getAid() + "|traceId=" + iVar.f340698g.getTraceid() + "|fromSource=" + iVar.f340701j + "|fromAdType=" + iVar.f340702k;
        }
        d0.a("ad_app_download_op_report", "1", 0, 5, str2);
        int i16 = iVar.f340701j;
        if (i16 == 0 || i16 == 2) {
            ArrayMap arrayMap = new ArrayMap();
            if (iVar.f340696e) {
                arrayMap.put("outSns", 1);
            }
            a.h(iVar.f340693b, iVar.f340694c, iVar.f340695d, 3, "0", arrayMap);
        }
        int i17 = iVar.f340702k;
        if (i17 == 0) {
            String str3 = iVar.f340694c;
            pw3.c cVar = new pw3.c(str3, iVar.f340695d, l0.y(str3), l0.I(iVar.f340694c), l0.G(iVar.f340694c));
            cVar.a((int) (System.currentTimeMillis() - iVar.f340699h));
            String str4 = iVar.f340700i;
            SnsMethodCalculate.markStartTimeMs("setAdReportParams", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
            cVar.f331391e = str4;
            SnsMethodCalculate.markEndTimeMs("setAdReportParams", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
            cVar.c(iVar.f340703l);
            z.e(cVar, 1);
        } else if (i17 == 1) {
            pw3.e eVar = new pw3.e();
            eVar.m(4001011);
            eVar.o(iVar.f340694c);
            eVar.p(l0.y(iVar.f340694c));
            eVar.n(l0.I(iVar.f340694c));
            eVar.q(l0.I(iVar.f340694c));
            eVar.k(4);
            eVar.d(iVar.f340700i);
            t0.a(eVar.a());
        }
        SnsMethodCalculate.markEndTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$DefaultInstalledWatcher");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher
    public boolean b(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("onAppUninstalled", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$DefaultInstalledWatcher");
        SnsMethodCalculate.markEndTimeMs("onAppUninstalled", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$DefaultInstalledWatcher");
        return false;
    }
}
