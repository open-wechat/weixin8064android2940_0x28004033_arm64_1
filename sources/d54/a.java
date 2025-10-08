package d54;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.h3;
import c75.s0;
import d05.z;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import s65.m0;
import y44.k;
import y44.m;

/* loaded from: classes9.dex */
public final class a extends m0 {
    @Override // s65.m0
    public long c(h3 h3Var) {
        long j16;
        View view;
        Context context;
        if (h3Var == null || (view = h3Var.itemView) == null || (context = view.getContext()) == null) {
            j16 = -1;
        } else {
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(m.class);
            o.f(c1VarA, "get(...)");
            j16 = ((m) c1VarA).f429764e;
        }
        return super.c(h3Var) + j16;
    }

    @Override // s65.m0
    public boolean d() {
        return false;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        o.g(parent, "parent");
        o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                y44.a aVar = obj instanceof y44.a ? (y44.a) obj : null;
                if (aVar != null) {
                    k kVar = m.f429761f;
                    Context context = s0Var.f20431e;
                    o.f(context, "getContext(...)");
                    m mVarB = kVar.b(context);
                    if (!z44.b.a(aVar)) {
                        String str = m.f429762g + mVarB.f429764e;
                        if (!o.b(aVar.f429747p1, str)) {
                            aVar.f429747p1 = str;
                            String field_sessionId = aVar.field_sessionId;
                            o.f(field_sessionId, "field_sessionId");
                            kVar.d(field_sessionId, 52);
                        }
                    }
                }
            }
        }
    }
}
