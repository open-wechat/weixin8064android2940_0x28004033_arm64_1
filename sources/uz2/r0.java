package uz2;

import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.x00;
import dz0.w6;
import pp2.t6;
import t32.c1;
import t32.r1;

/* loaded from: classes7.dex */
public final class r0 extends com.tencent.mm.sdk.event.n {
    public r0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        VoipEvent event = (VoipEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("VoipEvent=");
        x00 x00Var = event.f52286g;
        sb6.append(x00Var.f214525b);
        m2.j("Finder.GlobalPushNewXmlConsumer", sb6.toString(), null);
        if (x00Var.f214525b != 11) {
            return false;
        }
        t6 t6VarSd = ((w6) bv4.n0.c(w6.class)).sd();
        kotlin.jvm.internal.o.e(t6VarSd, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderGlobalPushNewXmlConsumer");
        ((r1) t6VarSd).c(500L, c1.f360405f);
        return false;
    }
}
