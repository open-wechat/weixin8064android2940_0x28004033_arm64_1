package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.HashMap;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hm4;
import wq4.r41;

/* loaded from: classes.dex */
public final class dy extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f126158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f126159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f126160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qy f126161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy(m82.h hVar, Continuation continuation, kotlinx.coroutines.x0 x0Var, long j16, qy qyVar) {
        super(2, continuation);
        this.f126158d = hVar;
        this.f126159e = x0Var;
        this.f126160f = j16;
        this.f126161g = qyVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dy(this.f126158d, continuation, this.f126159e, this.f126160f, this.f126161g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        dy dyVar = (dy) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dyVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LinkedList list = ((r41) ((m82.i) this.f126158d).f303345b).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject_screen_cast(...)");
        hm4 hm4Var = (hm4) ph5.n0.X(list);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (hm4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "requestFeedUrl: requestId=" + ah0.v.t(this.f126160f) + ", resultId=" + ah0.v.t(hm4Var.getLong(0)) + ", videoUrl=" + hm4Var.getString(1) + ", expired_time=" + hm4Var.getLong(2), null);
            ((HashMap) ((oh5.n) this.f126161g.f127558z).getValue()).put(new Long(hm4Var.getLong(0)), hm4Var);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", "requestFeedUrl: fail, resp is empty", null);
        }
        return f0Var2;
    }
}
