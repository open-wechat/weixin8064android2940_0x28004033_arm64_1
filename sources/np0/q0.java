package np0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f313191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(j2 j2Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f313190e = j2Var;
        this.f313191f = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f313190e, this.f313191f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313189d;
        j2 j2Var = this.f313190e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime seekTime = this.f313191f;
            kotlin.jvm.internal.o.f(seekTime, "$seekTime");
            this.f313189d = 1;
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
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = j2Var.getContext().getString(R.string.lww);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        return oh5.f0.f319900a;
    }
}
