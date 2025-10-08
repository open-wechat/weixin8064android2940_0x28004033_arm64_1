package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import pp2.f5;

/* loaded from: classes.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226259d;

    /* renamed from: e */
    public Object f226260e;

    /* renamed from: f */
    public int f226261f;

    /* renamed from: g */
    public final /* synthetic */ Object f226262g;

    /* renamed from: h */
    public final /* synthetic */ h0 f226263h;

    /* renamed from: i */
    public final /* synthetic */ long f226264i;

    /* renamed from: m */
    public final /* synthetic */ int f226265m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Object obj, h0 h0Var, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226262g = obj;
        this.f226263h = h0Var;
        this.f226264i = j16;
        this.f226265m = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f226262g, this.f226263h, this.f226264i, this.f226265m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Integer numB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226261f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = x.f226337c;
            Object obj2 = this.f226262g;
            String strC = wVar.c(obj2, "audience_username");
            if (strC != null && (numB = wVar.b(obj2, "op_type")) != null) {
                int iIntValue = numB.intValue();
                h0 h0Var = this.f226263h;
                long j16 = this.f226264i;
                int i17 = this.f226265m;
                this.f226259d = strC;
                this.f226260e = h0Var;
                this.f226261f = 1;
                kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar.j();
                h0Var.f226270d = new f0(h0Var, j16, i17, new us4.n(rVar));
                ((f5) bv4.n0.c(f5.class)).getClass();
                k32.w.f286066e.u(strC, iIntValue == 1, h0Var.f226270d);
                if (rVar.i() == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
