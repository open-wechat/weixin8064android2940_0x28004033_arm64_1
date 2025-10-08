package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f112027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f112028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f112029g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f112030h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(n0 n0Var, byte[] bArr, long j16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f112027e = n0Var;
        this.f112028f = bArr;
        this.f112029g = j16;
        this.f112030h = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f112027e, this.f112028f, this.f112029g, this.f112030h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112026d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(this.f112028f);
            long j16 = this.f112029g;
            long j17 = this.f112030h;
            this.f112026d = 1;
            int i17 = n0.f112554y;
            n0 n0Var = this.f112027e;
            n0Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.sdk.platformtools.m2.j(n0Var.f112555h, "join,liveId:" + j16, null);
            new i62.h(2, gVarB, j16, j17, null).j().K(new m0(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
