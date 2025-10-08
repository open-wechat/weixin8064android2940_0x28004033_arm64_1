package da3;

import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.x00;

/* loaded from: classes8.dex */
public final class p0 extends com.tencent.mm.sdk.event.n {
    public p0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        VoipEvent event = (VoipEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!rg0.j1.a()) {
            return false;
        }
        x00 x00Var = event.f52286g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "receive VoipEvent:[%s, %s]", Integer.valueOf(x00Var.f214529f), Integer.valueOf(x00Var.f214525b));
        int i16 = x00Var.f214525b;
        if (i16 != 7 && i16 != 3) {
            return false;
        }
        q0.f209499a.a(true);
        return false;
    }
}
