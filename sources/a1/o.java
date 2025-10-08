package a1;

import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f273e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u1 u1Var, Continuation continuation) {
        super(2, continuation);
        this.f273e = u1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f273e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272d;
        u1 u1Var = this.f273e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = u1Var.f324b;
            i3.m mVar = new i3.m(u1Var.f325c);
            this.f272d = 1;
            if (dVar.d(mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((p4) u1Var.f326d).setValue(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
