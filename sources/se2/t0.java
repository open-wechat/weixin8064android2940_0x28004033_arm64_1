package se2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qe2.l3;
import wq4.pr1;
import wq4.s00;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f355110e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355111f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tr1 f355112g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, String str, tr1 tr1Var, Continuation continuation) {
        super(2, continuation);
        this.f355110e = v0Var;
        this.f355111f = str;
        this.f355112g = tr1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f355110e, this.f355111f, this.f355112g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355109d;
        v0 v0Var = this.f355110e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l3 l3Var = l3.f336213a;
            long j16 = ((zd2.x0) v0Var.f355132a.S0().a(zd2.x0.class)).f444313m;
            byte[] bArr = ((zd2.x0) v0Var.f355132a.S0().a(zd2.x0.class)).f444314n;
            Context context = v0Var.f355133b.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            StringBuilder sb6 = new StringBuilder("claimByCustomize: ");
            String str = this.f355111f;
            sb6.append(str);
            String string = sb6.toString();
            s00 s00Var = new s00();
            s00Var.set(3, str);
            tr1 tr1Var = this.f355112g;
            this.f355109d = 1;
            obj = l3Var.h(j16, bArr, context, string, s00Var, tr1Var, this);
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
            ah0.v.V(new s0(v0Var, pr1Var));
        }
        return oh5.f0.f319900a;
    }
}
