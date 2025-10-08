package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ui1;

/* loaded from: classes.dex */
public final class hc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f106861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f106861d = hVar;
        this.f106862e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hc0(this.f106861d, continuation, this.f106862e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        hc0 hc0Var = (hc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hc0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ui1 ui1Var = (ui1) ((m82.i) this.f106861d).f303345b;
        StringBuilder sb6 = new StringBuilder("#requestFinderLiveEndNav good size=");
        kotlin.jvm.internal.h0 h0Var = this.f106862e;
        ui1 ui1Var2 = (ui1) h0Var.f292782d;
        sb6.append((ui1Var2 == null || (list = ui1Var2.getList(1)) == null) ? null : new Integer(list.size()));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", sb6.toString(), null);
        h0Var.f292782d = ui1Var;
        return oh5.f0.f319900a;
    }
}
