package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.storage.d3;
import java.util.Iterator;
import r53.c4;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: a */
    public static final i f139882a = new i();

    public final void a(d3 d3Var) {
        Iterator it = ((zq.c) zq.g.f(c4.class)).all().iterator();
        while (it.hasNext()) {
            c4 c4Var = (c4) ((zq.q) it.next()).get();
            if (c4Var != null) {
                ((u70.n0) c4Var).p(d3Var);
            }
        }
        h.f139878f.p(d3Var);
        StringBuilder sb6 = new StringBuilder("notifyBeforeAddContact ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateHelper", sb6.toString(), null);
    }

    public final void b(d3 d3Var) {
        Iterator it = ((zq.c) zq.g.f(c4.class)).all().iterator();
        while (it.hasNext()) {
        }
        h.f139878f.f(d3Var);
        StringBuilder sb6 = new StringBuilder("notifyBeforeAddOpenIMContact ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateHelper", sb6.toString(), null);
    }

    public final void c(d3 d3Var) {
        Iterator it = ((zq.c) zq.g.f(c4.class)).all().iterator();
        while (it.hasNext()) {
        }
        h.f139878f.v(d3Var);
        StringBuilder sb6 = new StringBuilder("notifyBeforeDelContact ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateHelper", sb6.toString(), null);
    }

    public final void d(d3 d3Var) {
        Iterator it = ((zq.c) zq.g.f(c4.class)).all().iterator();
        while (it.hasNext()) {
        }
        h.f139878f.r(d3Var);
        StringBuilder sb6 = new StringBuilder("notifyBeforeDelOpenIMContact ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateHelper", sb6.toString(), null);
    }
}
