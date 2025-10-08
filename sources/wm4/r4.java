package wm4;

import com.tencent.mm.plugin.xlabeffect.XLabEffectSettingView;

/* loaded from: classes13.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ XLabEffectSettingView f393919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(XLabEffectSettingView xLabEffectSettingView) {
        super(1);
        this.f393919d = xLabEffectSettingView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        hn0.q cameraView = this.f393919d.getCameraView();
        if (cameraView != null) {
            cameraView.t(new q4(iIntValue));
        }
        return oh5.f0.f319900a;
    }
}
