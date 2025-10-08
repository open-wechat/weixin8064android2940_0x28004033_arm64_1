package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import mx3.r1;

/* loaded from: classes4.dex */
public final class g implements r1 {

    /* renamed from: a */
    public final /* synthetic */ di5.p f339550a;

    public g(di5.p pVar) {
        this.f339550a = pVar;
    }

    @Override // mx3.r1
    public final int a(boolean z16, String str, Map map) {
        Object obj;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$request$1");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        j jVar = j.f339563a;
        SnsMethodCalculate.markStartTimeMs("access$optDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        SnsMethodCalculate.markStartTimeMs("optDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        if (map != null && (obj = map.get("dynamicCanvas")) != null && (obj instanceof String)) {
            str2 = (String) obj;
        }
        SnsMethodCalculate.markEndTimeMs("optDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        SnsMethodCalculate.markEndTimeMs("access$optDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        this.f339550a.invoke(Boolean.valueOf(z16), k.a(str2, str));
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$request$1");
        return 0;
    }
}
