package i72;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.widget.w7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f267947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(v3 v3Var, Continuation continuation) {
        super(2, continuation);
        this.f267947d = v3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t3(this.f267947d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        t3 t3Var = (t3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v3 v3Var = this.f267947d;
        if (v3Var.B3() instanceof Activity) {
            if (v3Var.f267978m == null) {
                v3Var.f267978m = new w7(v3Var.B3(), v3Var);
            }
            w7 w7Var = v3Var.f267978m;
            if (w7Var != null) {
                com.tencent.mm.plugin.finder.live.widget.d0.J(w7Var, null, false, 0, 7, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
