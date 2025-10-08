package m04;

import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlipView f301873a;

    public y(FlipView flipView) {
        this.f301873a = flipView;
    }

    @Override // m04.f
    public final String provide() {
        SnsMethodCalculate.markStartTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$2");
        String currentMaterialPath = this.f301873a.getCurrentMaterialPath();
        SnsMethodCalculate.markEndTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$2");
        return currentMaterialPath;
    }
}
