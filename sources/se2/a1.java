package se2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.n4;
import wq4.k21;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f354991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f354993f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String str, l1 l1Var, Continuation continuation) {
        super(2, continuation);
        this.f354992e = str;
        this.f354993f = l1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f354992e, this.f354993f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f354991d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g32.w0 w0Var = new g32.w0(this.f354992e, null, null, 0, null, null, null, null, 0, null, null, 2046, null);
            this.f354991d = 1;
            objB = ch0.h.b(w0Var, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objB;
        rv1 rv1Var = (rv1) ((k21) fVar.f66523d).getCustom(1);
        boolean zB = fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1 l1Var = this.f354993f;
        if (zB) {
            if (!(rv1Var == null)) {
                if (md2.o.c(rv1Var)) {
                    aj0.c.e(l1Var.f355047a.A, aj0.b.f3778l3, null, 2, null);
                } else {
                    String str = ((zd2.v0) l1Var.f355047a.P0(zd2.v0.class)).f444185n;
                    Context context = l1Var.f355048b.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ko2.e0 e0Var = new ko2.e0(context, n4.f304136f, 0, 4, null);
                    l1 l1Var2 = this.f354993f;
                    String str2 = this.f354992e;
                    e0Var.w(str, rv1Var, null);
                    e0Var.x(new z0(l1Var2, str, str2, rv1Var, e0Var));
                    e0Var.u();
                }
                return f0Var;
            }
        }
        m2.s(l1Var.f355051e, "get notice fail " + this.f354992e + ' ' + fVar.f66520a + ' ' + fVar.f66521b, null);
        return f0Var;
    }
}
