package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;

/* loaded from: classes9.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV5 f211646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f211647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5, boolean z16) {
        super(0);
        this.f211646d = audioPanelTaskBarViewV5;
        this.f211647e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5 = this.f211646d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(audioPanelTaskBarViewV5.getContext(), 1, false);
        boolean z16 = this.f211647e;
        i1Var.f198461i = new f1(z16);
        i1Var.f198469q = new g1(audioPanelTaskBarViewV5, z16);
        i1Var.u();
        return oh5.f0.f319900a;
    }
}
