package wz;

import ah0.v;
import com.tencent.mm.autogen.events.UpdateChatRoomSpamStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f extends n {
    public f() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        UpdateChatRoomSpamStatusEvent event = (UpdateChatRoomSpamStatusEvent) iEvent;
        o.g(event, "event");
        v.V(new e(event));
        return false;
    }
}
