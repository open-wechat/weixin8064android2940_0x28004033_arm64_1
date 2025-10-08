package com.tencent.mm.plugin.finder.feed.model;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class y9 {
    public y9(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.sdk.platformtools.c0 a() {
        return (com.tencent.mm.sdk.platformtools.c0) ((oh5.n) z9.f102642i).getValue();
    }

    public final boolean b() {
        return ((Boolean) ((oh5.n) z9.f102643j).getValue()).booleanValue();
    }

    public final s9 c(long j16) {
        if (!b()) {
            ConcurrentHashMap concurrentHashMap = z9.f102641h;
            if (!concurrentHashMap.containsKey(Long.valueOf(j16))) {
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("LoaderStateStore", "removeCache " + j16, null);
            return (s9) concurrentHashMap.remove(Long.valueOf(j16));
        }
        if (!a().f181998b.containsKey(Long.valueOf(j16))) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LoaderStateStore", "removeLruCache " + j16, null);
        s9 s9Var = (s9) a().b(Long.valueOf(j16));
        a().e(Long.valueOf(j16));
        return s9Var;
    }
}
