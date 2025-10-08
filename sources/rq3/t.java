package rq3;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.lite.logic.i0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.c0;
import cw3.p0;
import i40.b0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import mx3.o0;
import pw3.l0;
import qu3.f2;

@cv4.b
/* loaded from: classes4.dex */
public class t extends w implements c0 {

    /* renamed from: d */
    public final b0 f348643d = new s(this);

    public void aa(Context context, long j16, String str, p0 p0Var) {
        SnsMethodCalculate.markStartTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        m2.j("SnsAdService", "openAdCanvasById, canvasId=" + j16 + ", uxInfo=" + str + ", context=" + context + ", bundle=" + p0Var, null);
        SnsMethodCalculate.markStartTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        String strW = l0.w(str);
        SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        l0.e0(context, j16, strW, p0Var);
        SnsMethodCalculate.markEndTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.ad.SnsAdService");
    }

    public void da(long j16, String str, String str2, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("preloadAdCanvas", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        try {
            m2.j("SnsAdService", "preloadAdCanvas, canvasId=" + j16 + ", preloadInnerRes=" + z16 + ", preloadProcess=" + z17 + ", procName=" + z.f51272c + ", uxInfo=" + str + ", dynamicInfo=" + str2, null);
            String str3 = "";
            if (!TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
                String strW = l0.w(str);
                SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
                str3 = strW;
            }
            String strA = f2.a(str3, 0);
            if (a3.q()) {
                SnsMethodCalculate.markStartTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                o0.c(j16, z16, strA, str2);
                SnsMethodCalculate.markEndTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            } else {
                AdLandingPagesProxy.getInstance().doPreloadAdCanvas(j16, strA, str2, z16);
            }
            g0 g0Var = g0.INSTANCE;
            g0Var.y(1676, 21);
            if (z17) {
                l0.r0();
                g0Var.y(1676, 22);
            }
            if (z16) {
                g0Var.y(1676, 23);
            }
        } catch (Throwable th6) {
            m2.e("SnsAdService", "preloadAdCanvas, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("preloadAdCanvas", "com.tencent.mm.plugin.sns.ad.SnsAdService");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountInitialized", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        super.onAccountInitialized(context);
        m2.j("SnsAdService", "onAccountInitialized, hash=" + hashCode(), null);
        try {
            i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
            b0 b0Var = this.f348643d;
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            i0.f135345b.add(new WeakReference(b0Var));
        } catch (Throwable th6) {
            pw3.p.c("SnsAdSession_onAccountInitialized", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onAccountInitialized", "com.tencent.mm.plugin.sns.ad.SnsAdService");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        super.onAccountReleased(context);
        m2.j("SnsAdService", "onAccountReleased, hash=" + hashCode(), null);
        try {
            i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
            b0 b0Var = this.f348643d;
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            Iterator it = i0.f135345b.iterator();
            while (it.hasNext()) {
                b0 b0Var2 = (b0) ((WeakReference) it.next()).get();
                if (b0Var2 == null || b0Var2 == b0Var) {
                    it.remove();
                }
            }
            tq3.e.f366563a.d();
        } catch (Throwable th6) {
            pw3.p.c("SnsAdSession_onAccountReleased", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.ad.SnsAdService");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        super.onCreate(context);
        m2.j("SnsAdService", "onCreate, hash=" + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.SnsAdService");
    }
}
