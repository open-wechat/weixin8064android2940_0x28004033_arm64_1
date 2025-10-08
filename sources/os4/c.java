package os4;

import java.util.Iterator;
import zq.f2;

/* loaded from: classes9.dex */
public class c implements Runnable {
    public c(a aVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        f2 f2Var = f2.INSTANCE;
        f2Var.a(zq.n.class);
        Iterator it = f2Var.a(com.tencent.mm.sdk.event.n.class).all().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
