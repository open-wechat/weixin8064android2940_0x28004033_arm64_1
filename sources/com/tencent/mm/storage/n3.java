package com.tencent.mm.storage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class n3 implements e7 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f183645a = new ConcurrentHashMap();

    public n3(m3 m3Var) {
    }

    @Override // com.tencent.mm.storage.e7
    public int g0(d3 d3Var, boolean z16) {
        for (e7 e7Var : this.f183645a.keySet()) {
            int iG0 = e7Var.g0(d3Var, z16);
            if (iG0 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[replace] ret=%s listener=%s", Integer.valueOf(iG0), e7Var);
                return iG0;
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(f7.class)).all()) {
            int iG02 = ((f7) qVar.get()).g0(d3Var, z16);
            if (iG02 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[replace] ret=%s listener=%s", Integer.valueOf(iG02), qVar.get());
                return iG02;
            }
        }
        return -1;
    }

    @Override // com.tencent.mm.storage.e7
    public d3 get(String str) {
        for (e7 e7Var : this.f183645a.keySet()) {
            d3 d3Var = e7Var.get(str);
            if (d3Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[get] contact=" + d3Var.h1() + " listener=" + e7Var, null);
                return d3Var;
            }
        }
        Iterator it = ((zq.c) zq.g.f(f7.class)).all().iterator();
        while (it.hasNext()) {
            f7 f7Var = (f7) ((zq.q) it.next()).get();
            d3 d3Var2 = f7Var.get(str);
            if (d3Var2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[get] contact=" + d3Var2.h1() + " listener=" + f7Var, null);
                return d3Var2;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.storage.e7
    public void o0(final h7 h7Var, final d3 d3Var) {
        Iterator it = this.f183645a.keySet().iterator();
        while (it.hasNext()) {
            ((e7) it.next()).o0(h7Var, d3Var);
        }
        zq.g.b(f7.class, new zq.o() { // from class: com.tencent.mm.storage.n3$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((f7) nVar).o0(h7Var, d3Var);
                return false;
            }
        });
    }
}
