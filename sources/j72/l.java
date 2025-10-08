package j72;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qe2.l3;
import wq4.s00;
import wq4.ws1;
import wq4.ya4;

/* loaded from: classes3.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f278247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q01.b f278248f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ws1 f278249g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, q01.b bVar, ws1 ws1Var, Continuation continuation) {
        super(2, continuation);
        this.f278247e = qVar;
        this.f278248f = bVar;
        this.f278249g = ws1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f278247e, this.f278248f, this.f278249g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278246d;
        q01.b bVar = this.f278248f;
        q qVar = this.f278247e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l3 l3Var = l3.f336213a;
            long j16 = ((zd2.x0) qVar.f278306e.business(zd2.x0.class)).f444313m;
            byte[] bArr = ((zd2.x0) qVar.f278306e.business(zd2.x0.class)).f444314n;
            Context context = qVar.f278305d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = "claim addr:" + bVar.f332034m;
            s00 s00Var = new s00();
            s00Var.set(0, bVar.f332035n);
            s00Var.set(1, bVar.f332036o);
            s00Var.set(2, l3Var.d(bVar));
            String str2 = this.f278249g.f413671d;
            this.f278246d = 1;
            objE = l3Var.e(j16, bArr, context, str, s00Var, str2, this);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = obj;
        }
        ya4 ya4Var = (ya4) objE;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (ya4Var != null) {
            ah0.v.V(new k(qVar, ya4Var));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(qVar.f278307f, "claim addr:" + bVar.f332034m + " but resp is null!", null);
        }
        return f0Var2;
    }
}
