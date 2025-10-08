package oy4;

import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.m3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
        o.g(event, "event");
        List list = l.f323158d;
        m3 m3Var = event.f51420g;
        if (!((ArrayList) list).contains(m3Var.f213570a)) {
            return false;
        }
        Map map = l.f323159e;
        String configName = m3Var.f213570a;
        o.f(configName, "configName");
        map.put(configName, Integer.valueOf(qy1.d.g().i(m3Var.f213570a, 0, true, true)));
        return true;
    }
}
