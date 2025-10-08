package w0;

import android.view.View;
import android.widget.Magnifier;
import j1.d5;
import j1.r4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f387815d;

    /* renamed from: e */
    public /* synthetic */ Object f387816e;

    /* renamed from: f */
    public final /* synthetic */ s2 f387817f;

    /* renamed from: g */
    public final /* synthetic */ j2 f387818g;

    /* renamed from: h */
    public final /* synthetic */ View f387819h;

    /* renamed from: i */
    public final /* synthetic */ i3.f f387820i;

    /* renamed from: m */
    public final /* synthetic */ float f387821m;

    /* renamed from: n */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f387822n;

    /* renamed from: o */
    public final /* synthetic */ d5 f387823o;

    /* renamed from: p */
    public final /* synthetic */ d5 f387824p;

    /* renamed from: q */
    public final /* synthetic */ d5 f387825q;

    /* renamed from: r */
    public final /* synthetic */ d5 f387826r;

    /* renamed from: s */
    public final /* synthetic */ j1.u2 f387827s;

    /* renamed from: t */
    public final /* synthetic */ d5 f387828t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(s2 s2Var, j2 j2Var, View view, i3.f fVar, float f16, kotlinx.coroutines.flow.h2 h2Var, d5 d5Var, d5 d5Var2, d5 d5Var3, d5 d5Var4, j1.u2 u2Var, d5 d5Var5, Continuation continuation) {
        super(2, continuation);
        this.f387817f = s2Var;
        this.f387818g = j2Var;
        this.f387819h = view;
        this.f387820i = fVar;
        this.f387821m = f16;
        this.f387822n = h2Var;
        this.f387823o = d5Var;
        this.f387824p = d5Var2;
        this.f387825q = d5Var3;
        this.f387826r = d5Var4;
        this.f387827s = u2Var;
        this.f387828t = d5Var5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a2 a2Var = new a2(this.f387817f, this.f387818g, this.f387819h, this.f387820i, this.f387821m, this.f387822n, this.f387823o, this.f387824p, this.f387825q, this.f387826r, this.f387827s, this.f387828t, continuation);
        a2Var.f387816e = obj;
        return a2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        r2 r2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387815d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r2Var = (r2) this.f387816e;
            try {
                ResultKt.throwOnFailure(obj);
                ((t2) r2Var).f388053a.dismiss();
                return f0Var;
            } catch (Throwable th6) {
                th = th6;
                ((t2) r2Var).f388053a.dismiss();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f387816e;
        s2 s2Var = this.f387817f;
        j2 j2Var = this.f387818g;
        View view = this.f387819h;
        i3.f fVar = this.f387820i;
        r2 r2VarB = s2Var.b(j2Var, view, fVar, this.f387821m);
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        t2 t2Var = (t2) r2VarB;
        Magnifier magnifier = t2Var.f388053a;
        long jA = i3.r.a(magnifier.getWidth(), magnifier.getHeight());
        di5.l lVar = (di5.l) this.f387823o.getValue();
        if (lVar != null) {
            lVar.invoke(new i3.k(fVar.d(i3.r.b(jA))));
        }
        g0Var.f292780d = jA;
        kotlinx.coroutines.flow.l.o(new kotlinx.coroutines.flow.z1(this.f387822n, new y1(t2Var, null)), x0Var);
        try {
            kotlinx.coroutines.flow.j jVarF = r4.f(new z1(t2Var, this.f387820i, this.f387824p, this.f387825q, this.f387826r, this.f387827s, this.f387828t, g0Var, this.f387823o));
            this.f387816e = t2Var;
            this.f387815d = 1;
            Object objA = ((kotlinx.coroutines.flow.b) jVarF).a(al5.j0.f4213d, this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
            r2Var = t2Var;
            ((t2) r2Var).f388053a.dismiss();
            return f0Var;
        } catch (Throwable th7) {
            th = th7;
            r2Var = t2Var;
            ((t2) r2Var).f388053a.dismiss();
            throw th;
        }
    }
}
