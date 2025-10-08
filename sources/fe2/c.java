package fe2;

import androidx.appcompat.app.AppCompatActivity;
import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f228041e = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f228041e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228040d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            l5 l5Var = this.f228041e;
            long j16 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444313m;
            String str = ((zd2.x0) l5Var.c(zd2.x0.class)).f444321u;
            long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
            AppCompatActivity appCompatActivity = l5Var.f389182b;
            this.f228040d = 1;
            obj = ((f12.a1) qaVar).fa(j16, str, j17, appCompatActivity, this);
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
