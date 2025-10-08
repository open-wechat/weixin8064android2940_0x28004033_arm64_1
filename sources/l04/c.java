package l04;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFixedResolutionCameraKitPluginLayout f295069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SnsFixedResolutionCameraKitPluginLayout snsFixedResolutionCameraKitPluginLayout) {
        super(0);
        this.f295069d = snsFixedResolutionCameraKitPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$recordButton$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$recordButton$2");
        View viewFindViewById = this.f295069d.findViewById(R.id.lok);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$recordButton$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$recordButton$2");
        return viewFindViewById;
    }
}
