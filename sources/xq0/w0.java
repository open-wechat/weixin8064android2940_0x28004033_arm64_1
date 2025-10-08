package xq0;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f426789e = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f426789e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426788d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1Var = this.f426789e;
            this.f426788d = 1;
            Objects.toString(e1Var.f426317b);
            int iOrdinal = e1Var.f426317b.ordinal();
            obj = (iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8) ? Boolean.FALSE : e1Var.f426316a.F0(this);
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
