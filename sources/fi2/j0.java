package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;

/* loaded from: classes13.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(0);
        this.f229538d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.a
    public Object invoke() {
        int iR = yh0.c.R(false);
        int i16 = (iR == 5 || iR == 6) ? 2 : 0;
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229538d;
        yh0.c cVar = new yh0.c(playTogetherVoiceRoomLinkMicView.getContext(), i16, false);
        cVar.d(true);
        cVar.E(new z(playTogetherVoiceRoomLinkMicView));
        cVar.K(0);
        cVar.f423677f.f354646h = new i0(cVar, playTogetherVoiceRoomLinkMicView);
        return cVar;
    }
}
