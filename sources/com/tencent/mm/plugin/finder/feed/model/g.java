package com.tencent.mm.plugin.finder.feed.model;

import nt0.kc;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final o9 f102009a = new r9(30);

    public final void a(com.tencent.mm.plugin.finder.feed.model.internal.a adCache) {
        kotlin.jvm.internal.o.g(adCache, "adCache");
        r9 r9Var = (r9) this.f102009a;
        synchronized (r9Var) {
            r9Var.f102442a.put(Long.valueOf(adCache.f102090a), adCache);
        }
    }

    public final boolean b(long j16) {
        boolean zK;
        r9 r9Var = (r9) this.f102009a;
        synchronized (r9Var) {
            zK = r9Var.f102442a.k(Long.valueOf(j16));
        }
        return zK;
    }

    public final com.tencent.mm.plugin.finder.feed.model.internal.a c(long j16) {
        q9 q9Var;
        r9 r9Var = (r9) this.f102009a;
        synchronized (r9Var) {
            q9Var = (q9) r9Var.f102442a.get(Long.valueOf(j16));
            if (q9Var != null) {
                com.tencent.mm.plugin.finder.feed.model.internal.a aVar = (com.tencent.mm.plugin.finder.feed.model.internal.a) q9Var;
                if (!(kc.c() - aVar.f102091b < aVar.f102092c)) {
                    q9Var = null;
                }
            } else {
                q9Var = null;
            }
        }
        if (q9Var instanceof com.tencent.mm.plugin.finder.feed.model.internal.a) {
            return (com.tencent.mm.plugin.finder.feed.model.internal.a) q9Var;
        }
        return null;
    }

    public final void d(long j16) {
        r9 r9Var = (r9) this.f102009a;
        synchronized (r9Var) {
            r9Var.f102442a.remove(Long.valueOf(j16));
        }
    }
}
