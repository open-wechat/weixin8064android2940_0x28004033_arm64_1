package w34;

import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f388853d;

    public i(TalkRoomUI talkRoomUI, String str) {
        this.f388853d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        u34.l.ga().h(this.f388853d, 0);
    }
}
