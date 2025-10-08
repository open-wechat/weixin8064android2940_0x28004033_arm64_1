package com.tencent.mm.plugin.game.ui;

import java.util.List;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f132604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f132605e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(List list, di5.l lVar) {
        super(1);
        this.f132604d = list;
        this.f132605e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        y0 y0Var = y0.f133419d;
        List list = this.f132604d;
        ((a1.y0) LazyColumn).b(list.size(), null, new z0(y0Var, list), q1.i.c(-632812321, true, new a1(list, this.f132605e)));
        return oh5.f0.f319900a;
    }
}
