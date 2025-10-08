package ga4;

import bv4.n0;
import com.tencent.mm.autogen.events.TranslateMessageQueryStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.gz;

/* loaded from: classes7.dex */
public class l extends n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        TranslateMessageQueryStatusEvent translateMessageQueryStatusEvent = (TranslateMessageQueryStatusEvent) iEvent;
        gz gzVar = translateMessageQueryStatusEvent.f52243h;
        da4.g gVar = (da4.g) n0.c(da4.g.class);
        gVar.requireAccountInitialized();
        gzVar.f212973a = gVar.f209562d.f260289e.containsKey(translateMessageQueryStatusEvent.f52242g.f212875a);
        return true;
    }
}
