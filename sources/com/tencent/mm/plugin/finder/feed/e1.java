package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.al2;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f100751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f100752e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wi2.k f100753f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(j1 j1Var, al2 al2Var, wi2.k kVar) {
        super(1);
        this.f100751d = j1Var;
        this.f100752e = al2Var;
        this.f100753f = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c75.j it = (c75.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iIntValue = ((Number) a20.f118939a.d0().p()).intValue();
        al2 al2Var = this.f100752e;
        if (iIntValue == 1) {
            this.f100751d.u().f103194h.d(it, al2Var);
        } else {
            this.f100753f.da(it, al2Var);
        }
        return oh5.f0.f319900a;
    }
}
