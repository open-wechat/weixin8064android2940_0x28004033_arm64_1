package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f100835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f100836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(j1 j1Var, al2 al2Var) {
        super(1);
        this.f100835d = j1Var;
        this.f100836e = al2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c75.j it = (c75.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (((Number) a20.f118939a.d0().p()).intValue() == 1) {
            t0 t0VarU = this.f100835d.u();
            t0VarU.f103194h.c(it, this.f100836e);
        }
        return oh5.f0.f319900a;
    }
}
