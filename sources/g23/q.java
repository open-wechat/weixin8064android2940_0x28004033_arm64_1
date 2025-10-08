package g23;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;

/* loaded from: classes7.dex */
public final class q implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235210d;

    public q(c0 c0Var) {
        this.f235210d = c0Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        c0 c0Var = this.f235210d;
        LinearLayout linearLayoutJ3 = c0Var.J3();
        if (linearLayoutJ3 != null) {
            linearLayoutJ3.setPressed(true);
        }
        LinearLayout linearLayoutJ32 = c0Var.J3();
        if (linearLayoutJ32 != null) {
            linearLayoutJ32.performClick();
        }
        LinearLayout linearLayoutJ33 = c0Var.J3();
        if (linearLayoutJ33 != null) {
            linearLayoutJ33.postDelayed(new p(c0Var), 120L);
        }
    }
}
