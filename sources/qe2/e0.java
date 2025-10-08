package qe2;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pr1;
import wq4.s00;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f336131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f336132e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336133f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tr1 f336134g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(v0 v0Var, String str, tr1 tr1Var, Continuation continuation) {
        super(2, continuation);
        this.f336132e = v0Var;
        this.f336133f = str;
        this.f336134g = tr1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f336132e, this.f336133f, this.f336134g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f336131d;
        v0 v0Var = this.f336132e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l3 l3Var = l3.f336213a;
            long j16 = v0Var.f336275J;
            AppCompatActivity activity = v0Var.getActivity();
            StringBuilder sb6 = new StringBuilder("claimByCustomize: ");
            String str = this.f336133f;
            sb6.append(str);
            String string = sb6.toString();
            s00 s00Var = new s00();
            s00Var.set(3, str);
            tr1 tr1Var = this.f336134g;
            this.f336131d = 1;
            obj = l3Var.h(j16, null, activity, string, s00Var, tr1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pr1 pr1Var = (pr1) obj;
        if (pr1Var != null) {
            ah0.v.V(new d0(v0Var, pr1Var));
        }
        return oh5.f0.f319900a;
    }
}
