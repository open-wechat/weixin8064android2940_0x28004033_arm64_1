package qt3;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import i40.e0;
import i40.g0;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f340130a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final rt3.a f340131b;

    static {
        rt3.a aVar = new rt3.a();
        aVar.e(c.f340127d);
        f340131b = aVar;
    }

    public final boolean a(Context context, List list) {
        SnsMethodCalculate.markStartTimeMs("doPreloadClickInfoList", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("doPreloadClickInfoList", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rt3.f fVar = (rt3.f) it.next();
            Objects.toString(fVar);
            if (fVar instanceof rt3.c) {
                AdClickActionInfo adClickActionInfoC = ((rt3.c) fVar).c();
                if (adClickActionInfoC != null && adClickActionInfoC.f152821b == 23) {
                    boolean z16 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    e0 e0Var = new e0();
                    e0Var.f266646a = "wxalite0c45e912005759856ea55eb382e8c509";
                    e0Var.f266647b = "";
                    e0Var.f266648c = true;
                    g0 g0Var = (g0) n0.c(g0.class);
                    if (g0Var != null) {
                        ((com.tencent.mm.feature.lite.i) g0Var).jd(context, e0Var);
                    }
                    m2.j("AdVangoghCanvasPreloader", "preloadLiteApp, cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 114);
                    SnsMethodCalculate.markEndTimeMs("doPreloadClickInfoList", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
                    return true;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("doPreloadClickInfoList", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        return false;
    }
}
