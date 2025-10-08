package tz2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.z0;

/* loaded from: classes10.dex */
public class b extends z0 {

    /* renamed from: c, reason: collision with root package name */
    public final a f368265c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f368266d = false;

    public b(a aVar) {
        this.f368265c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, h3 h3Var) {
        if (h3Var instanceof a0) {
            ((a0) h3Var).a();
        }
        a aVar = this.f368265c;
        if (aVar != null) {
            aVar.a();
        }
        super.a(recyclerView, h3Var);
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, h3 h3Var) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i16 = 0;
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0;
        }
        int iH = ((LinearLayoutManager) layoutManager).H();
        int i17 = 12;
        if (iH == 0) {
            i16 = 12;
            i17 = 3;
        } else if (iH == 1) {
            i16 = 3;
        } else {
            i17 = 0;
        }
        return z0.g(i16, i17);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean e() {
        return false;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean f() {
        return this.f368266d;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, h3 h3Var, h3 h3Var2) {
        a aVar = this.f368265c;
        if (aVar != null) {
            return aVar.onMove(h3Var.getAdapterPosition(), h3Var2.getAdapterPosition());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.z0
    public void k(h3 h3Var, int i16) {
        if (i16 != 0) {
            if (h3Var instanceof a0) {
                ((a0) h3Var).g();
            }
            a aVar = this.f368265c;
            if (aVar != null) {
                aVar.onItemSelected(h3Var.getAdapterPosition());
            }
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(h3 h3Var, int i16) {
        a aVar = this.f368265c;
        if (aVar != null) {
            aVar.b(h3Var.getAdapterPosition());
        }
    }
}
