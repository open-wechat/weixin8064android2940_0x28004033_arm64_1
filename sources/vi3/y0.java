package vi3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class y0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382770d;

    /* renamed from: e */
    public final /* synthetic */ RecordConfigProvider f382771e;

    public y0(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, RecordConfigProvider recordConfigProvider) {
        this.f382770d = professionalCameraKitPluginLayout;
        this.f382771e = recordConfigProvider;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.b) obj).f298291a == 1) {
            ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382770d;
            professionalCameraKitPluginLayout.getKitContext().F3(7, new x0(professionalCameraKitPluginLayout, this.f382771e));
        }
    }
}
