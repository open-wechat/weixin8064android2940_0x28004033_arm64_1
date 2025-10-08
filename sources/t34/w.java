package t34;

import com.tencent.mm.autogen.events.TalkRoomeStatusBarHideEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        TalkRoomeStatusBarHideEvent talkRoomeStatusBarHideEvent = (TalkRoomeStatusBarHideEvent) iEvent;
        if (talkRoomeStatusBarHideEvent instanceof TalkRoomeStatusBarHideEvent) {
            return false;
        }
        m2.f("TalkRoomeStatusBarHideListener", "mismatch %s", talkRoomeStatusBarHideEvent.getClass().getName());
        return false;
    }
}
