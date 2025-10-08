package jm3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e2;

/* loaded from: classes3.dex */
public final class y extends e2 {

    /* renamed from: a */
    public final /* synthetic */ a0 f281353a;

    public y(a0 a0Var) {
        this.f281353a = a0Var;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        RecyclerView recyclerView;
        a0 a0Var = this.f281353a;
        if (a0Var.f281247g != -1 || (recyclerView = a0Var.f281250j) == null) {
            return;
        }
        recyclerView.post(new w(a0Var));
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        RecyclerView recyclerView;
        a0 a0Var = this.f281353a;
        if (a0Var.f281247g != -1 || (recyclerView = a0Var.f281250j) == null) {
            return;
        }
        recyclerView.post(new x(a0Var));
    }
}
