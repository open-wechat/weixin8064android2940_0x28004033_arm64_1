package wm4;

import com.tencent.mm.plugin.xlabeffect.XLabEffectSettingView;

/* loaded from: classes13.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ XLabEffectSettingView f393933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(XLabEffectSettingView xLabEffectSettingView) {
        super(1);
        this.f393933d = xLabEffectSettingView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        hn0.q cameraView = this.f393933d.getCameraView();
        if (cameraView != null) {
            cameraView.t(new s4(iIntValue));
        }
        return oh5.f0.f319900a;
    }
}
