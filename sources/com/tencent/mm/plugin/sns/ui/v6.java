package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class v6 extends p04.m {

    /* renamed from: e */
    public final WeakReference f160753e;

    public v6(WeakReference weakReference) {
        super(weakReference);
        this.f160753e = weakReference;
    }

    @Override // p04.m, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$NewSnsLabelNetCallback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        WeakReference weakReference = this.f160753e;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "[onSceneEnd] WeakRef null", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$NewSnsLabelNetCallback");
            return;
        }
        NewSnsLabelUI newSnsLabelUI = (NewSnsLabelUI) weakReference.get();
        if (newSnsLabelUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "[onSceneEnd] activity null", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$NewSnsLabelNetCallback");
            return;
        }
        super.onSceneEnd(i16, i17, str, n1Var);
        int i18 = NewSnsLabelUI.Q;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        SnsMethodCalculate.markStartTimeMs("isInTransforming", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        boolean z16 = newSnsLabelUI.f160822v;
        SnsMethodCalculate.markEndTimeMs("isInTransforming", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "[onSceneEnd] but not isInTransform", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$NewSnsLabelNetCallback");
            return;
        }
        if (n1Var.getType() == 218) {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            SnsMethodCalculate.markStartTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            newSnsLabelUI.f160822v = false;
            SnsMethodCalculate.markEndTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            if (n1Var instanceof com.tencent.mm.plugin.sns.model.q2) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                boolean z17 = newSnsLabelUI.F;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                if (z17) {
                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                    newSnsLabelUI.b7();
                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                    if (i16 == 0 && i17 == 0) {
                        long jP = ((com.tencent.mm.plugin.sns.model.q2) n1Var).P();
                        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                        Long l16 = newSnsLabelUI.H;
                        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                        if (jP == l16.longValue()) {
                            newSnsLabelUI.finish();
                            tw4.u7.h(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.j(R.string.z7));
                        }
                    } else {
                        newSnsLabelUI.finish();
                        tw4.u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.j(R.string.j_d));
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$NewSnsLabelNetCallback");
    }
}
