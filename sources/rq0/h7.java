package rq0;

import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f348001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cp0.t6 f348002g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(y8 y8Var, ClipSegment clipSegment, cp0.t6 t6Var, Continuation continuation) {
        super(2, continuation);
        this.f348000e = y8Var;
        this.f348001f = clipSegment;
        this.f348002g = t6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h7(this.f348000e, this.f348001f, this.f348002g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347999d;
        y8 y8Var = this.f348000e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f347999d = 1;
            if (y8Var.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.l.e(kotlinx.coroutines.internal.b0.f293133a, new g7(this.f348001f, this.f348002g, y8Var, null));
    }
}
