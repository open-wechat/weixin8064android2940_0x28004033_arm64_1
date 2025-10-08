package ie2;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f269522d;

    /* renamed from: e, reason: collision with root package name */
    public Object f269523e;

    /* renamed from: f, reason: collision with root package name */
    public int f269524f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f269525g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ he2.o0 f269526h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f269527i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, he2.o0 o0Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f269525g = kVar;
        this.f269526h = o0Var;
        this.f269527i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f269525g, this.f269526h, this.f269527i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        he2.o0 o0Var;
        k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f269524f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar2 = this.f269525g;
            he2.k kVar3 = kVar2.f269540d;
            di5.l lVar = kVar2.f269539c;
            View view = this.f269527i;
            if (kVar3 != null && lVar != null) {
                o0Var = this.f269526h;
                he2.b0 b0VarB = o0Var.b();
                this.f269522d = o0Var;
                this.f269523e = kVar2;
                this.f269524f = 1;
                if (b0VarB.h(1000L, view, kVar3, lVar, this) == aVar) {
                    return aVar;
                }
                kVar = kVar2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kVar = (k) this.f269523e;
        o0Var = (he2.o0) this.f269522d;
        ResultKt.throwOnFailure(obj);
        if (!o0Var.f260870j) {
            kVar.f269539c = null;
            kVar.f269540d = null;
        }
        return oh5.f0.f319900a;
    }
}
