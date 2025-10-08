package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z6 f348512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f348513f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f348514g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(z6 z6Var, ClipSegment clipSegment, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348512e = z6Var;
        this.f348513f = clipSegment;
        this.f348514g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y6(this.f348512e, this.f348513f, this.f348514g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348511d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            np0.b3 b3Var = this.f348512e.f348543w;
            this.f348511d = 1;
            b3Var.getClass();
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new np0.a3(this.f348514g, b3Var, this.f348513f, null), this);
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
