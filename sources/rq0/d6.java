package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w6 f347877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f347878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(w6 w6Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f347877e = w6Var;
        this.f347878f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d6(this.f347877e, this.f347878f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347876d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w6 w6Var = this.f347877e;
            pq0.a0 a0Var = w6Var.L3().f348262w;
            if (a0Var == null) {
                return f0Var;
            }
            for (pq0.r rVar : a0Var.f329777g.f329857e) {
                pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
                if (cVar != null) {
                    cVar.B(this.f347878f);
                }
            }
            w6Var.G3().S3();
            y8 y8VarG3 = w6Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            this.f347876d = 1;
            if (y8.i4(y8VarG3, false, ZeroTime, 0, false, null, this, 29, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
