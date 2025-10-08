package ke2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import od2.x4;
import od2.x6;
import od2.y6;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class k extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f288878a;

    public k(x xVar) {
        this.f288878a = xVar;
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
                x xVar = this.f288878a;
                x6 x6Var = (x6) ph5.n0.Y(xVar.f288937p.f318090s, y6Var.getAdapterPosition());
                if (x6Var != null && (x4Var = x6Var.f318695b) != null) {
                    Set set = xVar.f288938q;
                    if (!set.contains(x4Var.f318682a)) {
                        xVar.f288937p.C(1, x4Var);
                        set.add(x4Var.f318682a);
                    }
                }
            }
        }
    }
}
