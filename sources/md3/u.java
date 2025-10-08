package md3;

import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;

/* loaded from: classes10.dex */
public class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!pd3.l.k()) {
            return false;
        }
        j1.d().g(new nd3.p(13, null, 8, 0, ""));
        return false;
    }
}
