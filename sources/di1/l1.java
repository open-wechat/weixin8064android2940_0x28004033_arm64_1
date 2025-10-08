package di1;

import android.widget.ImageView;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelViewNew;

/* loaded from: classes9.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FloatBallAudioPanelViewNew f211660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(FloatBallAudioPanelViewNew floatBallAudioPanelViewNew) {
        super(0);
        this.f211660d = floatBallAudioPanelViewNew;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FloatBallAudioPanelViewNew.f87628h;
        FloatBallAudioPanelViewNew floatBallAudioPanelViewNew = this.f211660d;
        ImageView imageView = floatBallAudioPanelViewNew.f87630e;
        if (imageView != null) {
            imageView.setImageResource(floatBallAudioPanelViewNew.a(true));
        }
        return oh5.f0.f319900a;
    }
}
