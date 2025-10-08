package com.tencent.mm.plugin.emoji.sync;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import rd5.t0;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a */
    public k f92245a;

    public b() {
        c cVar = new c();
        cVar.f92246a = 1;
        zu0.a aVar = new zu0.a();
        int i16 = cVar.f92246a;
        cVar.f92247b = new d(i16, i16, aVar);
        e eVar = new e(cVar);
        synchronized (this) {
            if (this.f92245a == null) {
                this.f92245a = new k(eVar);
            } else {
                m2.j("MicroMsg.BKGLoader.BKGLoader", "[cpan] BKGLoader had init.", null);
            }
        }
    }

    public void a(jq.a aVar) {
        k kVar = this.f92245a;
        if (kVar.f92267i == null) {
            kVar.f92267i = new HashSet();
        }
        if (((HashSet) kVar.f92267i).contains(aVar)) {
            return;
        }
        ((HashSet) kVar.f92267i).add(aVar);
    }

    public void b() {
        ((t0) t0.f344539d).g(new a(this));
    }

    public void c(jq.a aVar) {
        k kVar = this.f92245a;
        if (kVar.f92267i == null) {
            kVar.f92267i = new HashSet();
        }
        if (((HashSet) kVar.f92267i).contains(aVar)) {
            ((HashSet) kVar.f92267i).remove(aVar);
        }
    }
}
