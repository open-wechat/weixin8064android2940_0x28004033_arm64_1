package ip1;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.repairer.config.serialize.RepairerConfigUseNewSerialize;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExptChangeEvent event = (ExptChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ra4.d.f343840c = qy1.d.g().c(new RepairerConfigUseNewSerialize()) != 1;
        m2.j("MicroMsg.XMLTelemetryHelperLog", "ExptChangeEvent() useLegacyParser: " + ra4.d.f343840c, null);
        return false;
    }
}
