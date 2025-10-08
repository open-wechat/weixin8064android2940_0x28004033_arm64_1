package com.tencent.mm.modelbase;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f66590a = new ConcurrentHashMap();

    public static n0 a(long j16) {
        n0 n0Var = (n0) f66590a.get(Long.valueOf(j16));
        if (n0Var != null) {
            return n0Var;
        }
        for (zq.q qVar : ((zq.c) zq.g.f(h1.class)).all()) {
            if (qVar.hasKey(Long.valueOf(j16))) {
                return (n0) qVar.get();
            }
        }
        return null;
    }
}
