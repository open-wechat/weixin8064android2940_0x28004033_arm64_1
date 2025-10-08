package np0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f313196d;

    /* renamed from: e */
    public final /* synthetic */ j2 f313197e;

    /* renamed from: f */
    public final /* synthetic */ MJTime f313198f;

    /* renamed from: g */
    public final /* synthetic */ s0 f313199g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(j2 j2Var, MJTime mJTime, s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f313197e = j2Var;
        this.f313198f = mJTime;
        this.f313199g = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f313197e, this.f313198f, this.f313199g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313196d;
        j2 j2Var = this.f313197e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime seekTime = this.f313198f;
            kotlin.jvm.internal.o.f(seekTime, "$seekTime");
            this.f313196d = 1;
            if (y8.T3(y8VarG3, null, seekTime, true, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pb pbVarL3 = j2Var.L3();
        String string = j2Var.getContext().getString(R.string.lmj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, this.f313199g.f313204a);
        return oh5.f0.f319900a;
    }
}
