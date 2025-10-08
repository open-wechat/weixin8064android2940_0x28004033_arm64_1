package co1;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.s1;

/* loaded from: classes5.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.CoreAccountInitializationNotifiedListener", "All account post reset", null);
        s1.b(false);
        return false;
    }
}
