package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348328e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s3(this.f348328e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348327d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5 c5Var = this.f348328e;
            MJTime mJTimeR3 = c5Var.M3().R3();
            y8 y8VarG3 = c5Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348327d = 1;
            if (y8.i4(y8VarG3, false, mJTimeR3, 0, false, null, this, 29, null) == aVar) {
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
