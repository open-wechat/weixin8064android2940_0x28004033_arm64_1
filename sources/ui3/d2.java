package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.VendorEffectSettingView;

/* loaded from: classes13.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ VendorEffectSettingView f373103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(VendorEffectSettingView vendorEffectSettingView) {
        super(1);
        this.f373103d = vendorEffectSettingView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        hn0.q cameraView = this.f373103d.getCameraView();
        if (cameraView != null) {
            cameraView.t(new c2(iIntValue));
        }
        return oh5.f0.f319900a;
    }
}
