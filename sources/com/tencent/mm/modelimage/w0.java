package com.tencent.mm.modelimage;

import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f67092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f67093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f67094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f67095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(kotlinx.coroutines.flow.j jVar, i8 i8Var, x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f67093e = jVar;
        this.f67094f = i8Var;
        this.f67095g = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f67093e, this.f67094f, this.f67095g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f67092d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0 v0Var = new v0(this.f67094f, this.f67095g);
            this.f67092d = 1;
            if (this.f67093e.a(v0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
