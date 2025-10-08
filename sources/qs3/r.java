package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import mx3.r1;

/* loaded from: classes.dex */
public final class r implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f339585a;

    public r(di5.p pVar) {
        this.f339585a = pVar;
    }

    @Override // mx3.r1
    public final int a(boolean z16, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$4");
        di5.p pVar = this.f339585a;
        if (pVar != null) {
            pVar.invoke(1, Boolean.valueOf(z16));
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$4");
        return 0;
    }
}
