package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        super(1);
        this.f211634d = audioPanelTaskBarViewRecommendV2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            int i16 = AudioPanelTaskBarViewRecommendV2.B;
            this.f211634d.q();
        }
        return oh5.f0.f319900a;
    }
}
