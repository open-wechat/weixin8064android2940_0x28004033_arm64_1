package wx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public abstract class b implements f {

    /* renamed from: a */
    public final int[] f417956a;

    /* renamed from: b */
    public final /* synthetic */ GLTextureView f417957b;

    public b(GLTextureView gLTextureView, int[] iArr) {
        this.f417957b = gLTextureView;
        SnsMethodCalculate.markStartTimeMs("filterConfigSpec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
        k kVar = GLTextureView.f156168r;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        int i16 = gLTextureView.f156177o;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        if (i16 != 2) {
            SnsMethodCalculate.markEndTimeMs("filterConfigSpec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
        } else {
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i17 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i17);
            iArr2[i17] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            SnsMethodCalculate.markEndTimeMs("filterConfigSpec", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
            iArr = iArr2;
        }
        this.f417956a = iArr;
    }
}
