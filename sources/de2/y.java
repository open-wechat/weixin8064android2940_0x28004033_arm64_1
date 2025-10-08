package de2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f210566e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f210567f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(tb2.e eVar, k4 k4Var, Continuation continuation) {
        super(2, continuation);
        this.f210566e = eVar;
        this.f210567f = k4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f210566e, this.f210567f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210565d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            x xVar = new x(this.f210567f);
            this.f210565d = 1;
            if (k4Var.t2(this.f210566e, xVar, this) == aVar) {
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
