package s72;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353494d;

    /* renamed from: e */
    public final /* synthetic */ long f353495e;

    /* renamed from: f */
    public final /* synthetic */ n3 f353496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(long j16, n3 n3Var, Continuation continuation) {
        super(2, continuation);
        this.f353495e = j16;
        this.f353496f = n3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(this.f353495e, this.f353496f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353494d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f353494d = 1;
            if (kotlinx.coroutines.j1.b(this.f353495e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        n3 n3Var = this.f353496f;
        ViewGroup viewGroup = n3Var.f353155m;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        n3Var.f353168z = true;
        return oh5.f0.f319900a;
    }
}
