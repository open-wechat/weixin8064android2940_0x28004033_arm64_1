package vi3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class x0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f382761e;

    public x0(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, RecordConfigProvider recordConfigProvider) {
        this.f382760d = professionalCameraKitPluginLayout;
        this.f382761e = recordConfigProvider;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Bundle bundle = ((li3.c) obj).f298295c;
        if (bundle != null) {
            int i16 = bundle.getInt("PARAM_1_INT");
            int i17 = ProfessionalCameraKitPluginLayout.f146637p1;
            ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382760d;
            RecordConfigProvider recordConfigProvider = this.f382761e;
            professionalCameraKitPluginLayout.L(recordConfigProvider, i16);
            professionalCameraKitPluginLayout.getRecorder().e(recordConfigProvider, true);
        }
    }
}
