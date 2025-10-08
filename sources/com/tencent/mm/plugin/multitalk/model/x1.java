package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f141393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f141394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f141395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f141396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f141397h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(a2 a2Var, byte[] bArr, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f141393d = a2Var;
        this.f141394e = bArr;
        this.f141395f = i16;
        this.f141396g = i17;
        this.f141397h = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f141393d, this.f141394e, this.f141395f, this.f141396g, this.f141397h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = (x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u73.n nVar = this.f141393d.f141075b;
        if (nVar != null) {
            byte[] buffer = this.f141394e;
            kotlin.jvm.internal.o.g(buffer, "buffer");
            ((u73.a) ((oh5.n) nVar.f370779e).getValue()).getClass();
            i4.INSTANCE.B(buffer, this.f141395f, this.f141396g, i61.s.CTRL_INDEX);
        }
        return oh5.f0.f319900a;
    }
}
