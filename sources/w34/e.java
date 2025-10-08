package w34;

import com.tencent.mm.plugin.talkroom.ui.TalkRoomAvatarsFrame;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes12.dex */
public class e implements d4 {

    /* renamed from: d */
    public final /* synthetic */ TalkRoomAvatarsFrame f388846d;

    public e(TalkRoomAvatarsFrame talkRoomAvatarsFrame) {
        this.f388846d = talkRoomAvatarsFrame;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = TalkRoomAvatarsFrame.f162548m;
        this.f388846d.a();
        return false;
    }
}
