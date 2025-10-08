package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordButton f426795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(RecordButton recordButton, Continuation continuation) {
        super(2, continuation);
        this.f426795d = recordButton;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w2(this.f426795d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w2 w2Var = (w2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        RecordButton.a(this.f426795d, false);
        return oh5.f0.f319900a;
    }
}
