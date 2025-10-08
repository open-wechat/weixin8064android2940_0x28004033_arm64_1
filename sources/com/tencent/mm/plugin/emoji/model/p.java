package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.storage.r4;
import nt0.w1;

/* loaded from: classes10.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str) {
        return q.f92200d.containsKey(str) || q.f92201e.containsKey(str);
    }

    public final boolean b() {
        if (q.f92202f == null) {
            q.f92202f = Boolean.valueOf(w1.z());
        }
        return kotlin.jvm.internal.o.b(q.f92202f, Boolean.TRUE);
    }

    public final void c() {
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        q.f92200d = r4.f().b().g1();
        q.f92201e.clear();
    }
}
