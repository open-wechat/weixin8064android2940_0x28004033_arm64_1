package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import s00.u0;

/* loaded from: classes13.dex */
public final class x implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f229594b;

    public x(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, long j16) {
        this.f229593a = playTogetherVoiceRoomLinkMicView;
        this.f229594b = j16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        StringBuilder sb6 = new StringBuilder("tryToNotifyLiveEnd liveStatus:");
        sb6.append(i16);
        sb6.append(", local liveId:");
        long j17 = this.f229594b;
        sb6.append(j17);
        sb6.append(" resp live id ");
        sb6.append(j16);
        sb6.append('!');
        String string = sb6.toString();
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229593a;
        PlayTogetherVoiceRoomLinkMicView.s(playTogetherVoiceRoomLinkMicView, string, 0, 2, null);
        if (j17 == j16 && i16 == 2) {
            yh0.c player = playTogetherVoiceRoomLinkMicView.getPlayer();
            if (player != null) {
                xh0.w.s(player, true, false, false, 6, null);
            }
            PlayTogetherVoiceRoomLinkMicView.h(playTogetherVoiceRoomLinkMicView);
        }
    }
}
