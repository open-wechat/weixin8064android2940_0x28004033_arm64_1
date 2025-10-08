package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s90 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x90 f127749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f127750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f127751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s90(x90 x90Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f127749d = x90Var;
        this.f127750e = i16;
        this.f127751f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s90(this.f127749d, this.f127750e, this.f127751f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s90 s90Var = (s90) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s90Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f127749d.B3();
        com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[onSIMCardChange] simType:" + this.f127750e + " reason:" + this.f127751f + "  " + Thread.currentThread().getName(), null);
        return oh5.f0.f319900a;
    }
}
