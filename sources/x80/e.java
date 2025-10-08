package x80;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s2;
import kotlin.jvm.internal.o;
import rg0.j1;
import zn3.g;
import zn3.h;

/* loaded from: classes.dex */
public final class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        s2 s2Var = event.f51400g;
        if (s2Var.f214046a != 97) {
            return false;
        }
        h hVar = (h) n0.c(h.class);
        hVar.getClass();
        if (s2Var.f214046a != 97 || s2Var.f214047b != 1) {
            return false;
        }
        m2.j("MicroMsg.ScanProductModelResLogic", "download res finish, path: " + s2Var.f214048c + ", fileVersion: " + s2Var.f214049d + ", fileUpdated: " + s2Var.f214050e, null);
        j1.e().j(new g(hVar, event));
        hVar.f446382d.a(4);
        return false;
    }
}
