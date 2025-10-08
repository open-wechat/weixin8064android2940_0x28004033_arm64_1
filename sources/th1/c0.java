package th1;

import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f364430d;

    /* renamed from: e, reason: collision with root package name */
    public int f364431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f364432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f364433g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h0 h0Var, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f364432f = h0Var;
        this.f364433g = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f364432f, this.f364433g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft4.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364431e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0 h0Var = this.f364432f;
            ft4.f fVarJ3 = h0Var.J3();
            kotlin.jvm.internal.o.d(fVarJ3);
            h0Var.f364477h = ((b2) fVarJ3.getState()).f364422f;
            this.f364430d = fVarJ3;
            this.f364431e = 1;
            obj = h0Var.I3(this);
            if (obj == aVar) {
                return aVar;
            }
            fVar = fVarJ3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (ft4.f) this.f364430d;
            ResultKt.throwOnFailure(obj);
        }
        fVar.v(new a((List) obj, null, 2, null));
        d05.e.launchUI$default(this.f364432f, null, null, new b0(this.f364433g, null), 3, null);
        return oh5.f0.f319900a;
    }
}
