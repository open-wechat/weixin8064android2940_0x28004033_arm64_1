package p04;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m implements u0 {

    /* renamed from: d */
    public final WeakReference f323577d;

    public m(WeakReference weakReference) {
        this.f323577d = weakReference;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$BaseSelectVisibleRangeNetCallback");
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz:[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        WeakReference weakReference = this.f323577d;
        if (weakReference == null) {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[onSceneEnd] WeakRef null", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$BaseSelectVisibleRangeNetCallback");
            return;
        }
        BaseSelectVisibleRangeUI baseSelectVisibleRangeUI = (BaseSelectVisibleRangeUI) weakReference.get();
        if (baseSelectVisibleRangeUI == null) {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[onSceneEnd] activity null", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$BaseSelectVisibleRangeNetCallback");
            return;
        }
        int i18 = BaseSelectVisibleRangeUI.E;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        boolean z16 = baseSelectVisibleRangeUI.f160822v;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$BaseSelectVisibleRangeNetCallback");
            return;
        }
        int type = n1Var.getType();
        if (type != 290) {
            if (type != 635) {
                if (type == 638) {
                    if (i16 == 0 && i17 == 0) {
                        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        throw null;
                    }
                    BaseSelectVisibleRangeUI.L6(baseSelectVisibleRangeUI);
                    m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz: error at modify label list!", null);
                }
            } else if (i16 == 0 && i17 == 0) {
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                SnsMethodCalculate.markStartTimeMs("addContactToLabels", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                ArrayList arrayList = baseSelectVisibleRangeUI.C;
                if (arrayList != null && arrayList.size() != 0) {
                    baseSelectVisibleRangeUI.C.iterator();
                    throw null;
                }
                SnsMethodCalculate.markEndTimeMs("addContactToLabels", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            } else {
                BaseSelectVisibleRangeUI.L6(baseSelectVisibleRangeUI);
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz: error at add contact label!", null);
            }
        } else if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[onSceneEnd] delete tag list success", null);
        } else {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz: error at delete tag list!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$BaseSelectVisibleRangeNetCallback");
    }
}
