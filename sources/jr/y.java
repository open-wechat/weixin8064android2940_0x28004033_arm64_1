package jr;

import com.tencent.mm.autogen.events.NewNotificationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.fl;

/* loaded from: classes8.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        fl flVar;
        NewNotificationEvent newNotificationEvent = (NewNotificationEvent) iEvent;
        x01.m mVarAa = x01.m.aa();
        mVarAa.getClass();
        if (newNotificationEvent == null || (flVar = newNotificationEvent.f51880g) == null) {
            return false;
        }
        boolean z16 = x8.f182599a;
        mVarAa.f419138d = System.currentTimeMillis();
        m2.j("MicroMsg.AiWeixinData", "wechat notification event talker[%s] unreadCount[%d] silence[%b]", flVar.f212814a, Integer.valueOf(flVar.f212815b), Boolean.valueOf(flVar.f212816c));
        return false;
    }
}
