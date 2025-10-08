package o05;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import ev0.t;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExptChangeEvent event = (ExptChangeEvent) iEvent;
        o.g(event, "event");
        ((oh5.n) t.F).getValue();
        return false;
    }
}
