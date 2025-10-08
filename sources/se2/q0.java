package se2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qe2.l3;
import wq4.pr1;
import wq4.s00;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f355092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q01.b f355093f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tr1 f355094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(v0 v0Var, q01.b bVar, tr1 tr1Var, Continuation continuation) {
        super(2, continuation);
        this.f355092e = v0Var;
        this.f355093f = bVar;
        this.f355094g = tr1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f355092e, this.f355093f, this.f355094g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objH;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355091d;
        q01.b bVar = this.f355093f;
        v0 v0Var = this.f355092e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l3 l3Var = l3.f336213a;
            long j16 = ((zd2.x0) v0Var.f355132a.P0(zd2.x0.class)).f444313m;
            byte[] bArr = ((zd2.x0) v0Var.f355132a.P0(zd2.x0.class)).f444314n;
            Context context = v0Var.f355133b.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = "claim addr:" + bVar.f332034m;
            s00 s00Var = new s00();
            s00Var.set(0, bVar.f332035n);
            s00Var.set(1, bVar.f332036o);
            s00Var.set(2, l3Var.d(bVar));
            tr1 tr1Var = this.f355094g;
            this.f355091d = 1;
            objH = l3Var.h(j16, bArr, context, str, s00Var, tr1Var, this);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objH = obj;
        }
        pr1 pr1Var = (pr1) objH;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (pr1Var != null) {
            ah0.v.V(new p0(v0Var, pr1Var));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("VisitorLotteryCardDoneWidget", "claim addr:" + bVar.f332034m + " but resp is null!", null);
        }
        return f0Var2;
    }
}
