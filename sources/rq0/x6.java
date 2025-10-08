package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348478d;

    /* renamed from: e */
    public final /* synthetic */ z6 f348479e;

    /* renamed from: f */
    public final /* synthetic */ ClipSegment f348480f;

    /* renamed from: g */
    public final /* synthetic */ MJTime f348481g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f348482h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(z6 z6Var, ClipSegment clipSegment, MJTime mJTime, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f348479e = z6Var;
        this.f348480f = clipSegment;
        this.f348481g = mJTime;
        this.f348482h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x6(this.f348479e, this.f348480f, this.f348481g, this.f348482h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348478d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            np0.b3 b3Var = this.f348479e.f348543w;
            this.f348478d = 1;
            b3Var.getClass();
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new np0.a3(this.f348481g, b3Var, this.f348480f, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f348482h.invoke((float[]) obj);
        return oh5.f0.f319900a;
    }
}
