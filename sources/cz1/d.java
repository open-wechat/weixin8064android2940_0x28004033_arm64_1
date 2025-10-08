package cz1;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.s2;

/* loaded from: classes9.dex */
public final class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a != 46 || s2Var.f214047b != 0) {
            return false;
        }
        m2.j("MicroMsg.ExtQbarDataManager", "hy: got ext qrcode config. trigger copy", null);
        w6.c(checkResUpdateCacheFileEvent.f51400g.f214048c, e.b());
        e.d();
        return false;
    }
}
