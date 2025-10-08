package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4;
import f74.b6;
import gf5.tc0;
import vj.g9;

/* loaded from: classes9.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV4 f211678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4) {
        super(0);
        this.f211678d = audioPanelTaskBarViewV4;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = AudioPanelTaskBarViewV4.B;
        zh1.p onEnterPlayerCallback = this.f211678d.getOnEnterPlayerCallback();
        if (onEnterPlayerCallback != null) {
            ((f44.a) onEnterPlayerCallback).a();
        }
        ((b6) ((g9) bv4.n0.c(g9.class))).ya(tc0.TingReportAction_ControlAreaClickRecent, null, null);
        return oh5.f0.f319900a;
    }
}
