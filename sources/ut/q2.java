package ut;

import com.tencent.mm.autogen.events.MsgSynchronizeABTestEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.xj;
import java.util.Map;

/* loaded from: classes13.dex */
public class q2 extends com.tencent.mm.sdk.event.n {
    public q2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MsgSynchronizeABTestEvent msgSynchronizeABTestEvent = (MsgSynchronizeABTestEvent) iEvent;
        if (msgSynchronizeABTestEvent != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive MsgSynchronizeABTestEvent.", null);
            com.tencent.mm.storage.c cVarG0 = com.tencent.mm.model.newabtest.a0.da().G0("100224");
            if (cVarG0.isValid()) {
                Map mapY0 = cVarG0.y0();
                n73.b.f309243a = x8.O((String) mapY0.get("SyncOpen"), 0);
                n73.b.f309244b = x8.O((String) mapY0.get("WindowsVersion"), 1644429312);
                n73.b.f309245c = x8.O((String) mapY0.get("MacVersion"), 302122240);
                n73.b.f309246d = x8.O((String) mapY0.get("MsgSyncSessionCount"), 50);
                n73.b.f309247e = x8.O((String) mapY0.get("MsgSyncMsgCount"), 20);
                n73.b.f309248f = x8.O((String) mapY0.get("MsgSyncSessionListCount"), 100);
                n73.b.f309249g = x8.O((String) mapY0.get("MsgSyncTimeLimit"), 3);
                n73.b.f309250h = x8.O((String) mapY0.get("MsgSyncAfterSleepSwitch"), 1);
                n73.b.f309251i = x8.O((String) mapY0.get("MsgSyncGetMoreSwitch"), 1);
                n73.b.f309252j = x8.O((String) mapY0.get("MsgSyncGetMoreMaxMsgCount"), 1000);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgSynchronizeConstants", "initMsgSynchronizeAbtest, SYNC_CLOSE:%d, WINDOWS_VERSION:%d, MAC_VERSION:%d, SESSION_COUNT:%d, MSG_COUNT%d, MSG_LIST_COUNT:%d, TIME_LIMIT:%d, AFTER_SLEEP_SWITCH:%d, GET_MORE_SWITCH:%d, GET_MORE_MAX_MSG_COUNT:%d", Integer.valueOf(n73.b.f309243a), Integer.valueOf(n73.b.f309244b), Integer.valueOf(n73.b.f309245c), Integer.valueOf(n73.b.f309246d), Integer.valueOf(n73.b.f309247e), Integer.valueOf(n73.b.f309248f), Integer.valueOf(n73.b.f309249g), Integer.valueOf(n73.b.f309250h), Integer.valueOf(n73.b.f309251i), Integer.valueOf(n73.b.f309252j));
            int i16 = n73.b.f309243a;
            xj xjVar = msgSynchronizeABTestEvent.f51846g;
            xjVar.f214581a = i16;
            xjVar.f214582b = n73.b.f309244b;
            xjVar.f214583c = n73.b.f309245c;
        }
        return false;
    }
}
