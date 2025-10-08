package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordButton f426816e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(RecordButton recordButton, Continuation continuation) {
        super(2, continuation);
        this.f426816e = recordButton;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x2(this.f426816e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426815d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426815d = 1;
            if (kotlinx.coroutines.j1.b(250L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        w2 w2Var = new w2(this.f426816e, null);
        this.f426815d = 2;
        if (kotlinx.coroutines.l.g(f3Var, w2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
