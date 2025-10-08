package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.c4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s1 implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsGalleryUI f301836a;

    public s1(SnsGalleryUI snsGalleryUI) {
        this.f301836a = snsGalleryUI;
    }

    @Override // m04.f
    public final String provide() {
        String strI;
        SnsMethodCalculate.markStartTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$2");
        SnsGalleryUI snsGalleryUI = this.f301836a;
        snsGalleryUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        c4 c4VarX6 = snsGalleryUI.X6();
        if (c4VarX6 == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            strI = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            strI = c4VarX6.i();
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        SnsMethodCalculate.markEndTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$2");
        return strI;
    }
}
