package w34;

import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.x5;

/* loaded from: classes13.dex */
public class l implements x5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388855a;

    public l(TalkRoomUI talkRoomUI) {
        this.f388855a = talkRoomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.x5
    public void onCompletion() {
        TalkRoomUI talkRoomUI = this.f388855a;
        talkRoomUI.f162572y.d();
        if (talkRoomUI.f162570w != 5) {
            return;
        }
        talkRoomUI.f162570w = 3;
        u34.l.ga().s();
        talkRoomUI.B.c(100L, 100L);
    }
}
