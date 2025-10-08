package te2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.fs1;
import wq4.ur1;

/* loaded from: classes.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f363933d;

    /* renamed from: e, reason: collision with root package name */
    public int f363934e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f363935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f363936g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ur1 f363937h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ us4.n f363938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, ur1 ur1Var, us4.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f363936g = context;
        this.f363937h = ur1Var;
        this.f363938i = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g0 g0Var = new g0(this.f363936g, this.f363937h, this.f363938i, continuation);
        g0Var.f363935f = obj;
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qp2.f fVar;
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363934e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f363935f;
            qp2.c cVar = qp2.f.f338740d;
            Context context = this.f363936g;
            qp2.f fVarA = qp2.c.a(cVar, context, context.getString(R.string.f46576zq), 500L, null, 8, null);
            fVarA.a();
            l0 l0Var = l0.f363972a;
            this.f363935f = x0Var2;
            this.f363933d = fVarA;
            this.f363934e = 1;
            Object objA = l0.a(l0Var, this.f363936g, this.f363937h, this);
            if (objA == aVar) {
                return aVar;
            }
            fVar = fVarA;
            x0Var = x0Var2;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qp2.f fVar2 = (qp2.f) this.f363933d;
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f363935f;
            ResultKt.throwOnFailure(obj);
            fVar = fVar2;
            x0Var = x0Var3;
        }
        oh5.l lVar = (oh5.l) obj;
        String str = (String) lVar.f319907d;
        fs1 fs1Var = (fs1) lVar.f319908e;
        if (fs1Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new f0(this.f363936g, fs1Var, str, this.f363938i, fVar, null), 2, null);
        } else {
            this.f363938i.a(new oh5.l("makeOrder fail", null));
            fVar.b();
        }
        return oh5.f0.f319900a;
    }
}
