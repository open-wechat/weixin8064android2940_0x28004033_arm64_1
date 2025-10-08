package w34;

import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388858d;

    public p(TalkRoomUI talkRoomUI) {
        this.f388858d = talkRoomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.TalkRoomUI", "seizeMicTimer reach", null);
        TalkRoomUI talkRoomUI = this.f388858d;
        if (talkRoomUI.f162570w != 5) {
            return false;
        }
        talkRoomUI.f162570w = 3;
        u34.l.ga().s();
        talkRoomUI.B.c(100L, 100L);
        return false;
    }
}
