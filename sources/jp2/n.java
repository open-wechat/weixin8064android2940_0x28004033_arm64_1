package jp2;

import gf5.k4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f281737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f281738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f281739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f281738e = oVar;
        this.f281739f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f281738e, this.f281739f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f281737d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = this.f281739f;
            k4 k4Var = kVar.f281720a;
            int i17 = kVar.f281721b;
            this.f281737d = 1;
            if (this.f281738e.b(k4Var, i17, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
