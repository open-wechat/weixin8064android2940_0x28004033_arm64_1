package l04;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFixedResolutionCameraKitPluginLayout f295068d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SnsFixedResolutionCameraKitPluginLayout snsFixedResolutionCameraKitPluginLayout) {
        super(0);
        this.f295068d = snsFixedResolutionCameraKitPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$opBtnArea$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$opBtnArea$2");
        View viewFindViewById = this.f295068d.findViewById(R.id.kik);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$opBtnArea$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$opBtnArea$2");
        return viewFindViewById;
    }
}
