package e90;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.ui.contact.h5;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes5.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
        o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        h5.e();
        return false;
    }
}
