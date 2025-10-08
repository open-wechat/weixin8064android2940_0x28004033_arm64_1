package cp0;

import android.view.View;

/* loaded from: classes12.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(q6 q6Var) {
        super(1);
        this.f204771d = q6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        q6 q6Var = this.f204771d;
        q6Var.q4();
        j5 j5Var = (j5) q6Var.f65158w;
        if (j5Var != null) {
            j5Var.D = false;
        }
        return Boolean.TRUE;
    }
}
