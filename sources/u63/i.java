package u63;

import com.tencent.mm.autogen.events.SnsGetVideoThumbEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;

/* loaded from: classes7.dex */
public class i extends n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsGetVideoThumbEvent snsGetVideoThumbEvent = (SnsGetVideoThumbEvent) iEvent;
        snsGetVideoThumbEvent.f52155h.f214410a = s63.d.p(snsGetVideoThumbEvent.f52154g.f214298a);
        return true;
    }
}
