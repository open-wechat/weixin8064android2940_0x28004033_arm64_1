package m62;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;

/* loaded from: classes7.dex */
public final class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ka kaVar = event.f51600g;
        if (kaVar.f213390b != 8 || kaVar.f213396h != 2) {
            return false;
        }
        long j16 = kaVar.f213389a;
        x xVar = x.f302881a;
        m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "liveEndListener recv liveId:".concat(ah0.v.t(j16)), null);
        dd2.v vVarB = x.b(x.f302881a);
        if (vVarB == null) {
            return false;
        }
        vVarB.G0(j16, true);
        return false;
    }
}
