package nr3;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class q5 {
    public static void a(Context context, com.tencent.mm.plugin.sns.storage.h hVar, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpScanUI", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ScanJumpHelper", "jumpScanUI, jumpInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("jumpScanUI", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ScanJumpHelper", "jumpScanUI, desc=" + hVar.f156279a + ", gestureId=" + hVar.f156280b + ", uxinfo=" + str, null);
        b(hVar, "");
        ScanGoodsRequest scanGoodsRequest = new ScanGoodsRequest();
        scanGoodsRequest.f149329m = 5;
        scanGoodsRequest.f149330n = 1;
        scanGoodsRequest.f149323d = true;
        scanGoodsRequest.f149324e = true;
        scanGoodsRequest.f149325f = true;
        scanGoodsRequest.f149326g = true;
        scanGoodsRequest.f149327h = true;
        scanGoodsRequest.f149337u = false;
        scanGoodsRequest.f149338v = true;
        scanGoodsRequest.f149336t = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 514);
        scanGoodsRequest.f149335s = hVar.f156279a;
        scanGoodsRequest.f149332p = mx3.t0.k(hVar.bgImageUrl);
        scanGoodsRequest.f149334r = mx3.t0.k(hVar.descIconUrl);
        scanGoodsRequest.f149333q = mx3.t0.k(hVar.detectSucIconUrl);
        if (scanGoodsRequest.f149328i == null) {
            scanGoodsRequest.f149328i = new Bundle();
        }
        scanGoodsRequest.f149328i.putString("key_sns_ad_ux_info", str);
        String strValueOf = String.valueOf(hVar.f156280b);
        if (scanGoodsRequest.f149328i == null) {
            scanGoodsRequest.f149328i = new Bundle();
        }
        scanGoodsRequest.f149328i.putString("key_gesture_id", strValueOf);
        ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (i16 == 7) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 8);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 9);
        }
        SnsMethodCalculate.markEndTimeMs("jumpScanUI", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
    }

    public static void b(com.tencent.mm.plugin.sns.storage.h hVar, String str) {
        SnsMethodCalculate.markStartTimeMs("preloadScanRes", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
        if (hVar != null) {
            qu3.x1.i(hVar.bgImageUrl, str, "preloadScanRes bgImage");
            qu3.x1.i(hVar.descIconUrl, str, "preloadScanRes descIcon");
            qu3.x1.i(hVar.detectSucIconUrl, str, "preloadScanRes succIcon");
        }
        SnsMethodCalculate.markEndTimeMs("preloadScanRes", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
    }
}
