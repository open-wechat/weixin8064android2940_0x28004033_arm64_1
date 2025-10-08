package nr2;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.FlutterVideoAggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        y yVarA = y.f313530d.a();
        yVarA.f313533b.f313452g.clear();
        HashMap map = yVarA.f313534c.f313455d;
        if (map == null) {
            return true;
        }
        map.clear();
        return true;
    }
}
