package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204948e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f204949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(i1 i1Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f204948e = i1Var;
        this.f204949f = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f204948e, this.f204949f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204947d;
        i1 i1Var = this.f204948e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime seekTime = this.f204949f;
            kotlin.jvm.internal.o.f(seekTime, "$seekTime");
            this.f204947d = 1;
            if (y8.T3(y8VarG3, null, seekTime, true, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = i1Var.getContext().getString(R.string.lww);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        return oh5.f0.f319900a;
    }
}
