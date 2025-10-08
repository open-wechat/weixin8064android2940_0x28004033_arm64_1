package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ gi1.b f211657d;

    /* renamed from: e */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211658e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(gi1.b bVar, AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        super(0);
        this.f211657d = bVar;
        this.f211658e = audioPanelTaskBarBaseView;
    }

    @Override // di5.a
    public Object invoke() {
        wt.z zVar = (wt.z) bv4.n0.c(wt.z.class);
        ((vt.b) zVar).O0(this.f211657d, 5, this.f211658e.getRecentPlayControlType());
        return oh5.f0.f319900a;
    }
}
