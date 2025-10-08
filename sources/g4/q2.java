package g4;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes12.dex */
public class q2 extends p2 {
    public q2(v2 v2Var, WindowInsets windowInsets) {
        super(v2Var, windowInsets);
    }

    @Override // g4.t2
    public v2 a() {
        return v2.h(this.f235929c.consumeDisplayCutout(), null);
    }

    @Override // g4.o2, g4.t2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return Objects.equals(this.f235929c, q2Var.f235929c) && Objects.equals(this.f235933g, q2Var.f235933g);
    }

    @Override // g4.t2
    public p f() {
        DisplayCutout displayCutout = this.f235929c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new p(displayCutout);
    }

    @Override // g4.t2
    public int hashCode() {
        return this.f235929c.hashCode();
    }

    public q2(v2 v2Var, q2 q2Var) {
        super(v2Var, q2Var);
    }
}
