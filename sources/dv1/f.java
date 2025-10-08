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
public final class f extends c2 {

    /* renamed from: d */
    public final ArrayList f216475d = new ArrayList();

    /* renamed from: e */
    public int f216476e = -1;

    /* renamed from: f */
    public p f216477f;

    /* renamed from: g */
    public di5.l f216478g;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f216475d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ou4.d dVar = (ou4.d) n0.Y(this.f216475d, i16);
        dw3 dw3Var = dVar != null ? dVar.f322550a : null;
        if (o.b(dw3Var, r.f439756t) ? true : o.b(dw3Var, r.f439758v)) {
            return 1;
        }
        return o.b(dw3Var, r.f439757u) ? 2 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        o.g(holder, "holder");
        ou4.d dVar = (ou4.d) n0.Y(this.f216475d, i16);
        if (dVar != null) {
            holder.h(i16, dVar.f322550a);
        }
        holder.itemView.setSelected(i16 == this.f216476e);
        di5.l lVar = this.f216478g;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a67, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new e(this, viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a6_, parent, false);
            o.f(viewInflate2, "inflate(...)");
            return new d(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a65, parent, false);
        o.f(viewInflate3, "inflate(...)");
        return new b(this, viewInflate3);
    }
}
