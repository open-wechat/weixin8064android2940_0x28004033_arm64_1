package ou0;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s2;
import rg0.j1;

/* loaded from: classes6.dex */
public class b extends n {
    public b() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        if (!j1.a()) {
            m2.s("MicroMsg.FontResLogic", "received CheckResUpdateCacheFileEvent when account was not ready, resType: %s, subType: %s", Integer.valueOf(checkResUpdateCacheFileEvent.f51400g.f214046a), Integer.valueOf(checkResUpdateCacheFileEvent.f51400g.f214047b));
            return false;
        }
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a != 57 || s2Var.f214047b != 1) {
            return false;
        }
        m2.j("MicroMsg.FontResLogic", "download res finish, path: %s, fileVersion: %s, fileUpdated: %s", s2Var.f214048c, Integer.valueOf(s2Var.f214049d), Boolean.valueOf(checkResUpdateCacheFileEvent.f51400g.f214050e));
        j1.e().j(new a(this, checkResUpdateCacheFileEvent));
        return false;
    }
}
