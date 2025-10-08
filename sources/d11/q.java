package d11;

import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.plugin.announcement.w;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeNativeMsgEvent revokeNativeMsgEvent = (RevokeNativeMsgEvent) iEvent;
        if (x8.K0(revokeNativeMsgEvent.f52061g.f212742b)) {
            return false;
        }
        w.aa(revokeNativeMsgEvent.f52061g.f212741a);
        return false;
    }
}
