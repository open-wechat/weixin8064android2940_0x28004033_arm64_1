package c14;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ g f19049a;

    public e(g gVar) {
        this.f19049a = gVar;
    }

    @Override // f65.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        h65.d dVar = (h65.d) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        c cVar = this.f19049a.f19051a;
        String str = (String) dVar.a(0);
        boolean zBooleanValue = ((Boolean) dVar.a(1)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) dVar.a(2)).booleanValue();
        int iIntValue = ((Integer) dVar.a(3)).intValue();
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doNpList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        cVar.f19045v.f(1, str, zBooleanValue, zBooleanValue2, iIntValue);
        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
        return null;
    }
}
