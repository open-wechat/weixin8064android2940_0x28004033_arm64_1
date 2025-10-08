package ie2;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f269600d;

    /* renamed from: e, reason: collision with root package name */
    public Object f269601e;

    /* renamed from: f, reason: collision with root package name */
    public int f269602f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f269603g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ he2.o0 f269604h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f269605i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, he2.o0 o0Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f269603g = b0Var;
        this.f269604h = o0Var;
        this.f269605i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f269603g, this.f269604h, this.f269605i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        he2.o0 o0Var;
        b0 b0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f269602f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b0 b0Var2 = this.f269603g;
            he2.k kVar = b0Var2.f269503d;
            di5.l lVar = b0Var2.f269502c;
            View view = this.f269605i;
            if (kVar != null && lVar != null) {
                o0Var = this.f269604h;
                he2.b0 b0VarB = o0Var.b();
                this.f269600d = o0Var;
                this.f269601e = b0Var2;
                this.f269602f = 1;
                if (b0VarB.h(1000L, view, kVar, lVar, this) == aVar) {
                    return aVar;
                }
                b0Var = b0Var2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b0Var = (b0) this.f269601e;
        o0Var = (he2.o0) this.f269600d;
        ResultKt.throwOnFailure(obj);
        if (!o0Var.f260870j) {
            b0Var.f269502c = null;
            b0Var.f269503d = null;
        }
        return oh5.f0.f319900a;
    }
}
