package wk2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.aw1;
import wq4.q52;

/* loaded from: classes3.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f392974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f392975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392976f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392977g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f392975e = b4Var;
        this.f392976f = eVar;
        this.f392977g = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f392975e, this.f392976f, this.f392977g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        uk2.h1 h1Var;
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392974d;
        b4 b4Var = this.f392975e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f392977g.f335607w;
            this.f392974d = 1;
            int i17 = b4.f392800q1;
            b4Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            q52 q52Var = new q52();
            tb2.e eVar = this.f392976f;
            q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
            aw1 aw1Var = new aw1();
            aw1Var.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
            aw1Var.set(2, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
            aw1Var.set(3, ah0.b0.h(((zd2.x0) eVar.a(zd2.x0.class)).f444314n));
            aw1Var.set(4, Long.valueOf(j16));
            i62.k0 k0Var = new i62.k0("/cgi-bin/mmbiz-bin/finderliveopenprehotproductprice", 7247, aw1Var, q52Var, null);
            Context context = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qp2.j.r(k0Var, context, null, 0L, 6, null);
            k0Var.j().K(new o1(nVar));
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
        if (((Boolean) objI).booleanValue()) {
            androidx.recyclerview.widget.c2 c2Var = b4Var.S;
            vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
            if (l1Var != null && (h1Var = l1Var.f383836w) != null && (iVar = h1Var.f373700h) != null) {
                iVar.M0(aj0.b.f3740b2, null);
            }
        } else {
            u7.g(b4Var.itemView.getContext(), b4Var.itemView.getContext().getString(R.string.m3w));
        }
        return oh5.f0.f319900a;
    }
}
