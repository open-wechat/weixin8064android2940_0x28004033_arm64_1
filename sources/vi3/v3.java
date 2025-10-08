package vi3;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y3 f382744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f382745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(y3 y3Var, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f382744d = y3Var;
        this.f382745e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f382744d, this.f382745e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v3 v3Var = (v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y3 y3Var = this.f382744d;
        TextView textViewG = y3Var.g();
        kotlin.jvm.internal.f0 f0Var = this.f382745e;
        textViewG.setText(String.valueOf(f0Var.f292775d));
        if (f0Var.f292775d == 0) {
            ui3.z.p(y3Var.f382779f, ui3.y.G2, null, 2, null);
            y3Var.g().setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
