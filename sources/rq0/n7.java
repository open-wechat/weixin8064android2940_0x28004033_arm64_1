package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f348185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y8 f348186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Timeline timeline, y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348185e = timeline;
        this.f348186f = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n7(this.f348185e, this.f348186f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348184d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SynthSpecWrapper synthSpecWrapperN = this.f348185e.n(false);
            if (synthSpecWrapperN == null) {
                return Boolean.FALSE;
            }
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            this.f348184d = 1;
            y8 y8Var = this.f348186f;
            y8Var.getClass();
            obj = kotlinx.coroutines.l.g(y8Var.f348523y, new y7(y8Var, false, synthSpecWrapperN, InvalidTime, true, null), this);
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
