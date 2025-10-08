package he2;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f260908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f260909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f260910g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b0 b0Var, View view, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f260908e = b0Var;
        this.f260909f = view;
        this.f260910g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f260908e, this.f260909f, this.f260910g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260907d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b0 b0Var = this.f260908e;
            View view = this.f260909f;
            k kVar = this.f260910g;
            h hVar = kVar.f260844f;
            long j16 = hVar.f260810h;
            int i17 = hVar.f260811i;
            boolean z16 = kVar.f260843e;
            this.f260907d = 1;
            obj = b0.e(b0Var, view, j16, i17, z16, this);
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
