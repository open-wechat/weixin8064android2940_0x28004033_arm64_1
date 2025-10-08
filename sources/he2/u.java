package he2;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f260892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f260893f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f260894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var, View view, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f260892e = b0Var;
        this.f260893f = view;
        this.f260894g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f260892e, this.f260893f, this.f260894g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260891d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f260894g.f260844f.f260807e;
            this.f260891d = 1;
            obj = this.f260892e.f(this.f260893f, j16, this);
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
