package wa3;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes.dex */
public final class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        int i16 = event.f51857g.f213155a;
        va3.w.f380690f = i16 != 2 ? i16 != 3 ? 0 : 1 : 2;
        return false;
    }
}
