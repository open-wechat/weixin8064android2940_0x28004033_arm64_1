package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV4 f211691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f211692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4, boolean z16) {
        super(0);
        this.f211691d = audioPanelTaskBarViewV4;
        this.f211692e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4 = this.f211691d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(audioPanelTaskBarViewV4.getContext(), 1, false);
        boolean z16 = this.f211692e;
        i1Var.f198461i = new v0(z16);
        i1Var.f198469q = new w0(audioPanelTaskBarViewV4, z16);
        i1Var.u();
        return oh5.f0.f319900a;
    }
}
