package g4;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class s2 extends r2 {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f235946q = 0;

    static {
        v2.h(WindowInsets.CONSUMED, null);
    }

    public s2(v2 v2Var, WindowInsets windowInsets) {
        super(v2Var, windowInsets);
    }

    @Override // g4.o2, g4.t2
    public final void d(View view) {
    }

    @Override // g4.o2, g4.t2
    public x3.d g(int i16) {
        return x3.d.b(this.f235929c.getInsets(u2.a(i16)));
    }

    @Override // g4.o2, g4.t2
    public x3.d h(int i16) {
        return x3.d.b(this.f235929c.getInsetsIgnoringVisibility(u2.a(i16)));
    }

    @Override // g4.o2, g4.t2
    public boolean p(int i16) {
        return this.f235929c.isVisible(u2.a(i16));
    }

    public s2(v2 v2Var, s2 s2Var) {
        super(v2Var, s2Var);
    }
}
