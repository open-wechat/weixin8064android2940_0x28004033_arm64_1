package rq0;

import android.view.SurfaceView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceView f348092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(y8 y8Var, SurfaceView surfaceView, Continuation continuation) {
        super(2, continuation);
        this.f348091d = y8Var;
        this.f348092e = surfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k7(this.f348091d, this.f348092e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348091d;
        return kotlinx.coroutines.l.e(y8Var.f348522x, new j7(y8Var, this.f348092e, null));
    }
}
