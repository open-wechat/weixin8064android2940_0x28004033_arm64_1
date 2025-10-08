package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m1 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ty3.j0 f301786a;

    public m1(ty3.j0 j0Var) {
        this.f301786a = j0Var;
    }

    @Override // m04.b
    public final com.tencent.mm.ui.widget.dialog.i1 provide() {
        SnsMethodCalculate.markStartTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$1");
        ty3.j0 j0Var = this.f301786a;
        j0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        l1 l1Var = j0Var.f368177i;
        SnsMethodCalculate.markEndTimeMs("getShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        com.tencent.mm.ui.widget.dialog.i1 i1VarD = l1Var != null ? l1Var.d() : null;
        SnsMethodCalculate.markEndTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$1");
        return i1VarD;
    }
}
