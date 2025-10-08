package ke2;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.aq1;
import wq4.tq1;

/* loaded from: classes3.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k72.r0 f288910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(k72.r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f288910e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f288910e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        tq1 tq1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288909d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = this.f288910e;
            this.f288909d = 1;
            obj = k72.r0.T3(r0Var, 0, 0, true, this, 3, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        aq1 aq1Var = (aq1) obj;
        LinkedList linkedList = (aq1Var == null || (tq1Var = aq1Var.f394995d) == null) ? null : tq1Var.f410945d;
        return linkedList == null ? ph5.p0.f327427d : linkedList;
    }
}
