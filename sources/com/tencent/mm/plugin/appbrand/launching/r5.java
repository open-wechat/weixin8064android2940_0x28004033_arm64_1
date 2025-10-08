package com.tencent.mm.plugin.appbrand.launching;

import wq4.ke;
import wq4.l53;

/* loaded from: classes8.dex */
public final class r5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f80229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(di5.l lVar) {
        super(1);
        this.f80229d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l53[] items = (l53[]) obj;
        kotlin.jvm.internal.o.g(items, "items");
        ke keVar = new ke();
        for (l53 l53Var : items) {
            if (l53Var != null) {
                keVar.f403070d.add(l53Var);
            }
        }
        this.f80229d.invoke(keVar);
        return oh5.f0.f319900a;
    }
}
