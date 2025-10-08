package wm4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f393801d;

    /* renamed from: e */
    public final /* synthetic */ int f393802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(int i16, Continuation continuation) {
        super(2, continuation);
        this.f393802e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f393802e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393801d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            i2 i2Var = new i2(this.f393802e, null);
            this.f393801d = 1;
            if (kotlinx.coroutines.l.g(o0Var, i2Var, this) == aVar) {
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
