package ns0;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.s2;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class v extends com.tencent.mm.sdk.event.n {
    public v() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        s2 s2Var = event.f51400g;
        if (s2Var.f214046a != 103) {
            return false;
        }
        int i16 = s2Var.f214047b;
        String str = s2Var.f214048c;
        boolean z16 = s2Var.f214050e;
        m2.j("MicroMsg.MassSdkResEventListener", "get res " + i16 + ", " + str + ", " + z16, null);
        if (str == null) {
            m2.s("MicroMsg.MassSdkResEventListener", "get res path is null", null);
            return false;
        }
        if (!z16) {
            return false;
        }
        t tVar = t.f313988a;
        ReentrantLock reentrantLock = t.f313991d;
        reentrantLock.lock();
        try {
            boolean zI = tVar.i(i16, str);
            w6.f(i.f313977c);
            if (!zI) {
                return false;
            }
            ((qw.a) ((rw.r) n0.c(rw.r.class))).sa(103, i16, -1);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }
}
