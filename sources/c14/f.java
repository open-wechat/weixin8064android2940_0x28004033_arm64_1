package c14;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ g f19050a;

    public f(g gVar) {
        this.f19050a = gVar;
    }

    @Override // f65.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("getSchedulerType", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        h65.e eVar = (h65.e) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        c cVar = this.f19050a.f19051a;
        String str = (String) eVar.a(0);
        int iIntValue = ((Integer) eVar.a(1)).intValue();
        boolean zBooleanValue = ((Boolean) eVar.a(2)).booleanValue();
        int iIntValue2 = ((Integer) eVar.a(3)).intValue();
        long jLongValue = ((Long) eVar.a(4)).longValue();
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doOtherList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        cVar.f19045v.g(1, str, iIntValue, zBooleanValue, jLongValue, iIntValue2);
        SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
        return null;
    }
}
