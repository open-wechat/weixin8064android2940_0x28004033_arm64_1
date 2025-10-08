package wr3;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class e implements l {

    /* renamed from: a, reason: collision with root package name */
    public boolean f416800a;

    public abstract String a();

    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
    }

    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
        xr3.c cVar = xr3.c.f427282a;
        SnsMethodCalculate.markStartTimeMs("getINSTANCE", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getINSTANCE$cp", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        SnsMethodCalculate.markEndTimeMs("access$getINSTANCE$cp", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        xr3.c cVar2 = xr3.c.f427282a;
        SnsMethodCalculate.markEndTimeMs("getINSTANCE", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        cVar2.a(String.valueOf(a()));
        if (!this.f416800a) {
            SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
            this.f416800a = true;
        }
        if (z16) {
            e();
        }
        d();
        b();
        SnsMethodCalculate.markStartTimeMs("getINSTANCE", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getINSTANCE$cp", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        SnsMethodCalculate.markEndTimeMs("access$getINSTANCE$cp", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        SnsMethodCalculate.markEndTimeMs("getINSTANCE", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
        cVar2.b(String.valueOf(a()));
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
        SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.BaseUIElement");
    }

    public abstract void e();
}
