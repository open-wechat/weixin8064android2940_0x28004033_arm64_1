package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q6 f204909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f204910f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(q6 q6Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f204909e = q6Var;
        this.f204910f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l6(this.f204909e, this.f204910f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204908d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q6 q6Var = this.f204909e;
            MJTime mJTimeL4 = q6Var.l4(null);
            this.f204908d = 1;
            if (q6.h4(q6Var, mJTimeL4, this.f204910f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
