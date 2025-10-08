package jk2;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import pp2.v5;
import wq4.pd2;

/* loaded from: classes2.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f280540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pd2 f280541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f280542f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f280543g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f280544h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280545i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280546m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280547n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v5 f280548o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(pd2 pd2Var, m0 m0Var, LinearLayout linearLayout, String str, ViewGroup viewGroup, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, v5 v5Var, Continuation continuation) {
        super(2, continuation);
        this.f280541e = pd2Var;
        this.f280542f = m0Var;
        this.f280543g = linearLayout;
        this.f280544h = str;
        this.f280545i = viewGroup;
        this.f280546m = c0Var;
        this.f280547n = c0Var2;
        this.f280548o = v5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f280541e, this.f280542f, this.f280543g, this.f280544h, this.f280545i, this.f280546m, this.f280547n, this.f280548o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objU9;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f280540d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(rw.u.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            rw.w wVarE5 = rw.u.e5((rw.u) mVarC, null, 1, null);
            pd2 pd2Var = this.f280541e;
            String string = pd2Var.getString(1);
            String string2 = pd2Var.getString(2);
            this.f280540d = 1;
            objU9 = rw.w.u9(wVarE5, string, false, string2, 0, 0, null, null, this, 120, null);
            if (objU9 == aVar) {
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
            objU9 = obj;
        }
        oh5.o oVar = (oh5.o) objU9;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        c0 c0Var = new c0(oVar, this.f280542f, this.f280543g, this.f280544h, this.f280545i, this.f280546m, this.f280547n, this.f280548o, null);
        this.f280540d = 2;
        if (kotlinx.coroutines.l.g(f3Var, c0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
