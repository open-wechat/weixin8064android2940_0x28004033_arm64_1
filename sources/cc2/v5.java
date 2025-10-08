package cc2;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22710d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22711e;

    /* renamed from: f, reason: collision with root package name */
    public Object f22712f;

    /* renamed from: g, reason: collision with root package name */
    public int f22713g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ boolean f22714h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w5 f22715i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p8 f22716m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f22717n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(w5 w5Var, p8 p8Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f22715i = w5Var;
        this.f22716m = p8Var;
        this.f22717n = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v5 v5Var = new v5(this.f22715i, this.f22716m, this.f22717n, continuation);
        v5Var.f22714h = ((Boolean) obj).booleanValue();
        return v5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v5) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22713g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22714h;
            dc2.e.e(this.f22715i, false, 1, null);
            p8 p8Var = this.f22716m;
            w5 w5Var = this.f22715i;
            View view = this.f22717n;
            this.f22710d = p8Var;
            this.f22711e = w5Var;
            this.f22712f = view;
            this.f22714h = z16;
            this.f22713g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(128, z16, true, new u5(z16, p8Var, w5Var, new us4.n(rVar), view));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
