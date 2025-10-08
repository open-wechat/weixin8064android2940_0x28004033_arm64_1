package wk2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.cu2;
import wq4.q52;
import wq4.s81;

/* loaded from: classes3.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f392789d;

    /* renamed from: e */
    public final /* synthetic */ b4 f392790e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f392791f;

    /* renamed from: g */
    public final /* synthetic */ qd2.m0 f392792g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(b4 b4Var, tb2.e eVar, qd2.m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f392790e = b4Var;
        this.f392791f = eVar;
        this.f392792g = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f392790e, this.f392791f, this.f392792g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392789d;
        qd2.m0 m0Var = this.f392792g;
        b4 b4Var = this.f392790e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cu2 cu2Var = m0Var.f335606v;
            this.f392789d = 1;
            int i17 = b4.f392800q1;
            b4Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            q52 q52Var = new q52();
            tb2.e eVar = this.f392791f;
            q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
            s81 s81Var = new s81();
            s81Var.set(0, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
            s81Var.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
            s81Var.set(2, j42.b.a(cu2Var));
            s81Var.set(3, 0);
            i62.k0 k0Var = new i62.k0("/cgi-bin/mmbiz-bin/finderliveaddproducttoshopbag", 8726, s81Var, q52Var, null);
            Context context = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qp2.j.r(k0Var, context, null, 500L, 2, null);
            k0Var.j().K(new l1(rVar));
            objI = rVar.i();
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        oh5.l lVar = (oh5.l) objI;
        if (((Boolean) lVar.f319907d).booleanValue()) {
            b4Var.M(m0Var);
        } else {
            CharSequence string = (CharSequence) lVar.f319908e;
            if (string.length() == 0) {
                string = b4Var.itemView.getContext().getString(R.string.dq_);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            u7.g(b4Var.itemView.getContext(), (String) string);
        }
        return oh5.f0.f319900a;
    }
}
