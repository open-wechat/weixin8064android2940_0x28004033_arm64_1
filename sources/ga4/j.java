package ga4;

import bv4.n0;
import com.tencent.mm.autogen.events.TranslateMessageEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;

/* loaded from: classes4.dex */
public class j extends n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((da4.g) n0.c(da4.g.class)).f209565g.post(new i(this, (TranslateMessageEvent) iEvent));
        return true;
    }
}
