package lp3;

import androidx.appcompat.app.AppCompatActivity;
import i90.z0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f299059d;

    /* renamed from: e, reason: collision with root package name */
    public int f299060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f299061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f299062g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i90.b f299063h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.l lVar, AppCompatActivity appCompatActivity, i90.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f299061f = lVar;
        this.f299062g = appCompatActivity;
        this.f299063h = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f299061f, this.f299062g, this.f299063h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299060e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) j1.u().d().l(6, null);
            if (str == null) {
                str = "";
            }
            boolean zK = wk5.n0.K(str);
            di5.l lVar2 = this.f299061f;
            if (zK) {
                z0 z0Var = new z0();
                z0Var.f268548a = 1;
                lVar2.invoke(z0Var);
                return f0Var;
            }
            g gVar = g.f299100a;
            this.f299059d = lVar2;
            this.f299060e = 1;
            obj = g.a(gVar, this.f299062g, this.f299063h, this);
            if (obj == aVar) {
                return aVar;
            }
            lVar = lVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (di5.l) this.f299059d;
            ResultKt.throwOnFailure(obj);
        }
        lVar.invoke(obj);
        return f0Var;
    }
}
