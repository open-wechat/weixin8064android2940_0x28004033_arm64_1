package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f110885f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(m82.h hVar, Continuation continuation, kotlin.jvm.internal.c0 c0Var, z2 z2Var) {
        super(2, continuation);
        this.f110883d = hVar;
        this.f110884e = c0Var;
        this.f110885f = z2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f110883d, continuation, this.f110884e, this.f110885f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2 q2Var = (q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f110883d).f303333b;
        this.f110884e.f292771d = false;
        ch0.j jVar = aVar2.f303331a;
        Integer num = jVar != null ? new Integer(jVar.f23798f) : null;
        ch0.j jVar2 = aVar2.f303331a;
        String str = jVar2 != null ? jVar2.f23799g : null;
        Integer num2 = jVar2 != null ? new Integer(jVar2.f23797e) : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f110885f.f111084d, "modifyCityShow fail, errCode: " + num + " errType: " + num2 + " errMsg: " + str, null);
        return oh5.f0.f319900a;
    }
}
