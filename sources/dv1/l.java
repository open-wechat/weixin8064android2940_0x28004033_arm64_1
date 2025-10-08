package dv1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.dw3;
import yu1.r;

/* loaded from: classes10.dex */
public final class l extends c2 {

    /* renamed from: d */
    public final ArrayList f216484d = new ArrayList();

    /* renamed from: e */
    public p f216485e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f216484d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ou4.d dVarV = v(i16);
        dw3 dw3Var = dVarV != null ? dVarV.f322550a : null;
        yu1.l lVar = r.f439752p;
        if (o.b(dw3Var, r.f439753q)) {
            return 1;
        }
        return o.b(dw3Var, r.f439755s) ? true : o.b(dw3Var, r.f439754r) ? 2 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h holder = (h) h3Var;
        o.g(holder, "holder");
        ou4.d dVarV = v(i16);
        if (dVarV != null) {
            holder.h(i16, dVarV.f322550a);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a64, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new i(this, viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a63, parent, false);
            o.f(viewInflate2, "inflate(...)");
            return new k(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a66, parent, false);
        o.f(viewInflate3, "inflate(...)");
        return new j(this, viewInflate3);
    }

    public final ou4.d v(int i16) {
        return (ou4.d) n0.Y(this.f216484d, i16);
    }
}
