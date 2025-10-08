package w34;

import android.content.res.Resources;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388854d;

    public k(TalkRoomUI talkRoomUI) {
        this.f388854d = talkRoomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        m2.j("MicroMsg.TalkRoomUI", "onSeizeMicSuccess expired to execute", null);
        int i16 = TalkRoomUI.Q;
        this.f388854d.M6();
        return false;
    }
}
