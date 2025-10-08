package m04;

import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x2 implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f301872a;

    public x2(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f301872a = snsOnlineVideoActivity;
    }

    @Override // m04.f
    public final String provide() {
        SnsMethodCalculate.markStartTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$2");
        String strX6 = this.f301872a.X6();
        SnsMethodCalculate.markEndTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$2");
        return strX6;
    }
}
