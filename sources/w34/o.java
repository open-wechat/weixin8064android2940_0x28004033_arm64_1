package w34;

import android.content.res.Resources;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class o implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388857d;

    public o(TalkRoomUI talkRoomUI) {
        this.f388857d = talkRoomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        int i16 = TalkRoomUI.Q;
        this.f388857d.I6();
        return false;
    }
}
