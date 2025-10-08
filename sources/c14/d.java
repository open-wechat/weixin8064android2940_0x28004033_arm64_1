package c14;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ g f19048a;

    public d(g gVar) {
        this.f19048a = gVar;
    }

    @Override // f65.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        h65.d dVar = (h65.d) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        c cVar = this.f19048a.f19051a;
        String str = (String) dVar.a(0);
        boolean zBooleanValue = ((Boolean) dVar.a(1)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) dVar.a(2)).booleanValue();
        int iIntValue = ((Integer) dVar.a(3)).intValue();
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doFpList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        cVar.f19045v.e(1, str, zBooleanValue, zBooleanValue2, iIntValue);
        SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
        return null;
    }
}
