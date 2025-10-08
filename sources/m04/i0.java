package m04;

import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FlipView f301739d;

    /* renamed from: e */
    public final /* synthetic */ int f301740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(FlipView flipView, int i16) {
        super(1);
        this.f301739d = flipView;
        this.f301740e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markStartTimeMs("access$markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        SnsMethodCalculate.markStartTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        StringBuilder sb6 = new StringBuilder("markTokenDone, token: ");
        int i16 = this.f301740e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", sb6.toString(), null);
        WeakHashMap weakHashMap = j0.f301748a;
        if (weakHashMap == null) {
            SnsMethodCalculate.markEndTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        } else {
            FlipView flipView = this.f301739d;
            HashSet hashSet = (HashSet) weakHashMap.get(flipView);
            if (hashSet != null && hashSet.remove(Integer.valueOf(i16)) && hashSet.isEmpty() && weakHashMap.remove(flipView) != null && weakHashMap.isEmpty()) {
                j0.f301748a = null;
            }
            SnsMethodCalculate.markEndTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        }
        SnsMethodCalculate.markEndTimeMs("access$markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        return f0Var;
    }
}
