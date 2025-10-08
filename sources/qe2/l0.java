package qe2;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pr1;
import wq4.s00;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f336207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f336208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q01.b f336209f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tr1 f336210g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(v0 v0Var, q01.b bVar, tr1 tr1Var, Continuation continuation) {
        super(2, continuation);
        this.f336208e = v0Var;
        this.f336209f = bVar;
        this.f336210g = tr1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f336208e, this.f336209f, this.f336210g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f336207d;
        v0 v0Var = this.f336208e;
        q01.b bVar = this.f336209f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l3 l3Var = l3.f336213a;
            long j16 = v0Var.f336275J;
            AppCompatActivity activity = v0Var.getActivity();
            String str = "claim addr:" + bVar.f332034m;
            s00 s00Var = new s00();
            s00Var.set(0, bVar.f332035n);
            s00Var.set(1, bVar.f332036o);
            s00Var.set(2, l3Var.d(bVar));
            tr1 it = this.f336210g;
            kotlin.jvm.internal.o.f(it, "$it");
            this.f336207d = 1;
            obj = l3Var.h(j16, null, activity, str, s00Var, it, this);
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
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (pr1Var != null) {
            ah0.v.V(new k0(v0Var, pr1Var));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryAudienceUIC", "claim addr:" + bVar.f332034m + " but resp is null!", null);
        }
        return f0Var2;
    }
}
