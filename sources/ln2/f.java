package ln2;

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

/* loaded from: classes10.dex */
public final class f extends c2 {

    /* renamed from: d */
    public final ArrayList f298842d = new ArrayList();

    /* renamed from: e */
    public int f298843e;

    /* renamed from: f */
    public String f298844f;

    /* renamed from: g */
    public boolean f298845g;

    /* renamed from: h */
    public p f298846h;

    /* renamed from: i */
    public di5.l f298847i;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f298842d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return o.b((ou4.d) n0.Y(this.f298842d, i16), g.f298848a) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c holder = (c) h3Var;
        o.g(holder, "holder");
        ou4.d dVar = (ou4.d) n0.Y(this.f298842d, i16);
        o.d(dVar);
        holder.h(i16, dVar.f322550a);
        di5.l lVar = this.f298847i;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.agb, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new d(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.aga, parent, false);
        o.f(viewInflate2, "inflate(...)");
        return new e(this, viewInflate2);
    }
}
