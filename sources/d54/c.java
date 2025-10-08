package d54;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import c75.s0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import s65.m0;
import y44.k;
import y44.m;

/* loaded from: classes9.dex */
public final class c extends m0 {
    @Override // s65.m0
    public boolean d() {
        return false;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        y44.e eVar;
        o.g(parent, "parent");
        o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
            if (s0Var != null && (eVar = (y44.e) s0Var.f20435i) != null) {
                k kVar = m.f429761f;
                Context context = s0Var.f20431e;
                o.f(context, "getContext(...)");
                String str = m.f429762g + kVar.b(context).f429764e;
                if (!o.b(eVar.N, str)) {
                    o.g(str, "<set-?>");
                    eVar.N = str;
                    String field_session_id = eVar.field_session_id;
                    o.f(field_session_id, "field_session_id");
                    kVar.d(field_session_id, 101);
                }
            }
        }
    }
}
