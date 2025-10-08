package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.xh1;

/* loaded from: classes.dex */
public final class ur extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f113341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs f113342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(m82.h hVar, Continuation continuation, zs zsVar, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f113341d = hVar;
        this.f113342e = zsVar;
        this.f113343f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ur(this.f113341d, continuation, this.f113342e, this.f113343f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ur urVar = (ur) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        urVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xh1 xh1Var = (xh1) ((m82.i) this.f113341d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f113342e.f113832J, "[cgiSendWxGift] success, resp = " + ah0.b0.g(xh1Var), null);
        this.f113343f.f292771d = true;
        return oh5.f0.f319900a;
    }
}
