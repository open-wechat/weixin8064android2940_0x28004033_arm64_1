package ko1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;
import java.util.List;

/* loaded from: classes8.dex */
public final class g1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public List f292013d = ph5.p0.f327427d;

    /* renamed from: e */
    public boolean[] f292014e = new boolean[0];

    /* renamed from: f */
    public final /* synthetic */ CleanCacheSubListUI f292015f;

    public g1(CleanCacheSubListUI cleanCacheSubListUI) {
        this.f292015f = cleanCacheSubListUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f292013d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        h1 holder = (h1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.f292026d = i16;
        holder.f292027e.setChecked(this.f292014e[i16]);
        com.tencent.mm.plugin.appbrand.appstorage.l0 l0Var = (com.tencent.mm.plugin.appbrand.appstorage.l0) this.f292013d.get(i16);
        holder.f292028f.setText(l0Var.f71856c);
        holder.f292029g.setText(ho1.l0.b(l0Var.f71857d));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e0i, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new h1(this.f292015f, viewInflate);
    }
}
