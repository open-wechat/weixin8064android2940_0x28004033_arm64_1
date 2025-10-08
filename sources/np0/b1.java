package np0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313071e = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f313071e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313070d;
        j2 j2Var = this.f313071e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f313070d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j2Var.getClass();
        MJID mjid = (MJID) com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(j2Var, "NARRATION_SEGMENT_ID", null, 2, null);
        if (mjid != null) {
            j2Var.u4(mjid);
        }
        return oh5.f0.f319900a;
    }
}
