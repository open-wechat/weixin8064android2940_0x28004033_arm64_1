package com.tencent.mm.plugin.finder.storage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.o61;

/* loaded from: classes6.dex */
public final class o20 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r20 f120125d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o20(r20 r20Var) {
        super(1);
        this.f120125d = r20Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o61 it = (o61) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfigInitExptData", r20.a(this.f120125d, "before callback config "), null);
        ConcurrentHashMap concurrentHashMapC = this.f120125d.c();
        r20 r20Var = this.f120125d;
        synchronized (concurrentHashMapC) {
            for (Map.Entry entry : concurrentHashMapC.entrySet()) {
                r20Var.d(((n20) entry.getValue()).f120069a, ((n20) entry.getValue()).f120070b, ((n20) entry.getValue()).f120071c);
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfigInitExptData", r20.a(r20Var, "after callback config "), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
