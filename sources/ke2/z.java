package ke2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.Iterator;
import java.util.List;
import od2.d7;
import od2.x4;
import od2.x6;
import od2.y6;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class z extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f288948a;

    public z(d0 d0Var) {
        this.f288948a = d0Var;
    }

    @Override // s65.m0
    public float b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0.5f;
    }

    @Override // s65.m0
    public boolean d() {
        return false;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        x4 x4Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            y6 y6Var = h3Var instanceof y6 ? (y6) h3Var : null;
            if (y6Var != null) {
                d0 d0Var = this.f288948a;
                d7 d7Var = d0Var.f288846f;
                if (d7Var == null) {
                    kotlin.jvm.internal.o.o("rvAdapter");
                    throw null;
                }
                x6 x6Var = (x6) ph5.n0.Y(d7Var.f318090s, y6Var.getAdapterPosition());
                if (x6Var != null && (x4Var = x6Var.f318695b) != null && !d0Var.getExposedSet().contains(x4Var.f318682a)) {
                    d7 d7Var2 = d0Var.f288846f;
                    if (d7Var2 == null) {
                        kotlin.jvm.internal.o.o("rvAdapter");
                        throw null;
                    }
                    d7Var2.C(1, x4Var);
                    d0Var.getExposedSet().add(x4Var.f318682a);
                }
            }
        }
    }
}
