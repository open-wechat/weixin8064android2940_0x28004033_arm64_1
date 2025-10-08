package fi2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(0);
        this.f229510d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f229510d.getContext().getResources().getDimensionPixelSize(R.dimen.f36530db));
    }
}
