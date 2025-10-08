package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a72;

/* loaded from: classes.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f347782d;

    /* renamed from: e */
    public final /* synthetic */ o1 f347783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f347783e = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f347783e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347782d;
        o1 o1Var = this.f347783e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = new a1(o1Var, null);
            this.f347782d = 1;
            obj = kotlinx.coroutines.y3.c(5000L, a1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "onPermissionsGranted: delay isRequestPermission " + o1Var.f348203w, null);
        ((w0) o1Var.f348206z).invoke((a72) obj);
        return oh5.f0.f319900a;
    }
}
