package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cb extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f111423d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f111424e;

    /* renamed from: f */
    public final /* synthetic */ int f111425f;

    /* renamed from: g */
    public final /* synthetic */ jb f111426g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(m82.h hVar, Continuation continuation, kotlin.jvm.internal.c0 c0Var, int i16, jb jbVar) {
        super(2, continuation);
        this.f111423d = hVar;
        this.f111424e = c0Var;
        this.f111425f = i16;
        this.f111426g = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cb(this.f111423d, continuation, this.f111424e, this.f111425f, this.f111426g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        cb cbVar = (cb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f111424e.f292771d = true;
        ah0.v.V(new eb(this.f111425f, this.f111426g));
        return oh5.f0.f319900a;
    }
}
