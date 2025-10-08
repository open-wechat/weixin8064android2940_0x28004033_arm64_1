package uz2;

import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.oh;
import dz0.w6;
import pp2.t6;
import t32.c1;
import t32.r1;

/* loaded from: classes7.dex */
public final class l0 extends com.tencent.mm.sdk.event.n {
    public l0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        oh ohVar = event.f51785g;
        if (ohVar.f213766a == 0) {
            return false;
        }
        m2.j("Finder.GlobalPushNewXmlConsumer", "change tab event tab=" + ohVar.f213766a, null);
        t6 t6VarSd = ((w6) bv4.n0.c(w6.class)).sd();
        kotlin.jvm.internal.o.e(t6VarSd, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderGlobalPushNewXmlConsumer");
        ((r1) t6VarSd).c(500L, c1.f360403d);
        return false;
    }
}
