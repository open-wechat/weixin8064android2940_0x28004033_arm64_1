package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.x60;

/* loaded from: classes3.dex */
public final class lv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x60 f431213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cw f431214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv(x60 x60Var, cw cwVar, Continuation continuation) {
        super(2, continuation);
        this.f431213e = x60Var;
        this.f431214f = cwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lv(this.f431213e, this.f431214f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((lv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431212d;
        x60 x60Var = this.f431213e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long integer = x60Var.getInteger(9) * 1000;
            this.f431212d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        x60Var.set(9, 0);
        cw cwVar = this.f431214f;
        com.tencent.mm.sdk.platformtools.m2.j(cwVar.f430411m, "onCritQuestInfoChanged STAGE_QUEST_ANNOUNCING stage_time_left countDown, emit", null);
        cwVar.P3(cwVar.f430416r);
        return oh5.f0.f319900a;
    }
}
