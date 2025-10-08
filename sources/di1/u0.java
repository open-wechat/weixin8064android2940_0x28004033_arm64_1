package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4;
import f74.b6;
import f74.q5;
import vj.g9;

/* loaded from: classes9.dex */
public final class u0 implements zh1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f211682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV4 f211683b;

    public u0(boolean z16, AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4) {
        this.f211682a = z16;
        this.f211683b = audioPanelTaskBarViewV4;
    }

    @Override // zh1.n
    public void onEnter() {
        b6 b6Var = (b6) ((g9) bv4.n0.c(g9.class));
        if (b6Var.da()) {
            b6Var.Ca(new q5(b6Var, this.f211682a));
        }
        zh1.p onEnterPlayerCallback = this.f211683b.getOnEnterPlayerCallback();
        if (onEnterPlayerCallback != null) {
            ((f44.a) onEnterPlayerCallback).a();
        }
    }
}
