package di1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelView;

/* loaded from: classes4.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FloatBallAudioPanelView f211650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(FloatBallAudioPanelView floatBallAudioPanelView) {
        super(0);
        this.f211650d = floatBallAudioPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f211650d.getResources().getDimensionPixelSize(R.dimen.cn));
    }
}
