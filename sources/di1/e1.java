package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;
import f74.b6;
import f74.q5;
import vj.g9;

/* loaded from: classes9.dex */
public final class e1 implements zh1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f211635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV5 f211636b;

    public e1(boolean z16, AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5) {
        this.f211635a = z16;
        this.f211636b = audioPanelTaskBarViewV5;
    }

    @Override // zh1.n
    public void onEnter() {
        b6 b6Var = (b6) ((g9) bv4.n0.c(g9.class));
        if (b6Var.da()) {
            b6Var.Ca(new q5(b6Var, this.f211635a));
        }
        zh1.p onEnterPlayerCallback = this.f211636b.getOnEnterPlayerCallback();
        if (onEnterPlayerCallback != null) {
            ((f44.a) onEnterPlayerCallback).a();
        }
    }
}
