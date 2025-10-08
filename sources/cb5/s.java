package cb5;

import android.view.MotionEvent;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f21987d;

    /* renamed from: e */
    public final /* synthetic */ bb5.g f21988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(f0 f0Var, bb5.g gVar) {
        super(1);
        this.f21987d = f0Var;
        this.f21988e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent it = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f21987d;
        f0Var.f21904b = false;
        f0Var.f21905c = false;
        f0Var.f21906d = null;
        f0Var.f21907e = false;
        f0Var.f21908f = null;
        f0Var.f21909g = wa5.l.f390250b;
        x0 x0Var = f0Var.f21910h;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new r(this.f21988e, null), 2, null);
        return oh5.f0.f319900a;
    }
}
