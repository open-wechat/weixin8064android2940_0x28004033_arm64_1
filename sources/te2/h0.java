package te2;

import android.content.Context;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import wq4.ur1;

/* loaded from: classes.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f363943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ur1 f363944f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f363945g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, ur1 ur1Var, us4.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f363943e = context;
        this.f363944f = ur1Var;
        this.f363945g = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f363943e, this.f363944f, this.f363945g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363942d;
        Context context = this.f363943e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            this.f363942d = 1;
            obj = ((w6) f5Var).lh(context, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) ((oh5.l) obj).f319907d).booleanValue()) {
            l0 l0Var = l0.f363972a;
            this.f363942d = 2;
            if (l0Var.e(context, this.f363944f, this) == aVar) {
                return aVar;
            }
        } else {
            this.f363945g.a(new oh5.l("not enough pay", null));
        }
        return oh5.f0.f319900a;
    }
}
