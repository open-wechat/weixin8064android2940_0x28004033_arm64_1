package ld2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dy1;

/* loaded from: classes9.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f297765d;

    /* renamed from: e */
    public final /* synthetic */ v0 f297766e;

    /* renamed from: f */
    public final /* synthetic */ int f297767f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f297768g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(m82.h hVar, Continuation continuation, v0 v0Var, int i16, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f297765d = hVar;
        this.f297766e = v0Var;
        this.f297767f = i16;
        this.f297768g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f297765d, continuation, this.f297766e, this.f297767f, this.f297768g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dy1 dy1Var = (dy1) ((m82.i) this.f297765d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f297766e.f297817m, "doSubscribe consume type " + this.f297767f, null);
        com.tencent.mm.protobuf.g byteString = dy1Var.getByteString(2);
        this.f297768g.f292782d = byteString != null ? byteString.g() : null;
        return oh5.f0.f319900a;
    }
}
