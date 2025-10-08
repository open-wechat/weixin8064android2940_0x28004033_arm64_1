package mv0;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes8.dex */
public class o0 extends com.tencent.mm.sdk.event.n {
    public o0() {
        super(0);
    }

    public static boolean b() {
        return x8.H1(Long.valueOf(x8.r1((Long) j1.u().d().l(81938, null))).longValue()) * 1000 > 86400000;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        b();
        if (!b()) {
            return false;
        }
        if (c.f307174f == null) {
            c.f307174f = new c();
        }
        c.f307174f.a();
        return false;
    }
}
