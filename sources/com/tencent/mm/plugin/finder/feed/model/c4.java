package com.tencent.mm.plugin.finder.feed.model;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f101882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f101883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f101884f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h42.a f101885g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(e4 e4Var, int i16, int i17, h42.a aVar) {
        super(0);
        this.f101882d = e4Var;
        this.f101883e = i16;
        this.f101884f = i17;
        this.f101885g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        h42.a ev5;
        h42.d dVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e4 e4Var = this.f101882d;
        di5.p pVar = e4Var.f101958m;
        LinkedList linkedList = pVar != null ? (LinkedList) pVar.invoke(Integer.valueOf(this.f101883e), Integer.valueOf(this.f101884f)) : null;
        com.tencent.mm.sdk.platformtools.m2.j(e4Var.f101955g, "getData duration:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        e4Var.t0().post(new b4(linkedList, e4Var));
        Iterator it = e4Var.f101964s.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ev5 = this.f101885g;
            if (!zHasNext) {
                break;
            }
            n nVar = (n) ((p9) ((Map.Entry) it.next()).getValue());
            nVar.getClass();
            kotlin.jvm.internal.o.g(ev5, "ev");
            if (ev5 instanceof h42.s) {
                ah0.v.V(new m(nVar, ev5, linkedList));
            }
        }
        com.tencent.mm.plugin.finder.feed.o9 o9Var = e4Var.f101963r;
        if (o9Var != null && (dVar = o9Var.f102778i) != null) {
            dVar.n0(ev5);
        }
        return oh5.f0.f319900a;
    }
}
