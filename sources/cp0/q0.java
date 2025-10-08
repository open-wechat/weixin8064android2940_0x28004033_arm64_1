package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f204983d;

    /* renamed from: e */
    public final /* synthetic */ i1 f204984e;

    /* renamed from: f */
    public final /* synthetic */ MJTime f204985f;

    /* renamed from: g */
    public final /* synthetic */ s0 f204986g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(i1 i1Var, MJTime mJTime, s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f204984e = i1Var;
        this.f204985f = mJTime;
        this.f204986g = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f204984e, this.f204985f, this.f204986g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204983d;
        i1 i1Var = this.f204984e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            this.f204983d = 1;
            if (y8VarG3.U3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                pb pbVarL3 = i1Var.L3();
                String string = i1Var.getContext().getString(R.string.lmj);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                pbVarL3.l4(string, this.f204986g.f205020a);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        MJTime seekTime = this.f204985f;
        kotlin.jvm.internal.o.f(seekTime, "$seekTime");
        this.f204983d = 2;
        if (y8.T3(y8VarG32, null, seekTime, true, this, 1, null) == aVar) {
            return aVar;
        }
        pb pbVarL32 = i1Var.L3();
        String string2 = i1Var.getContext().getString(R.string.lmj);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        pbVarL32.l4(string2, this.f204986g.f205020a);
        return oh5.f0.f319900a;
    }
}
