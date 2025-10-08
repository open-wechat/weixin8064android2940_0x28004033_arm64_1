package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        super(0);
        this.f211661d = audioPanelTaskBarBaseView;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarBaseView audioPanelTaskBarBaseView = this.f211661d;
        ah0.v.V(new n(audioPanelTaskBarBaseView, audioPanelTaskBarBaseView.getCurrentAudioPlayingInfo()));
        return oh5.f0.f319900a;
    }
}
