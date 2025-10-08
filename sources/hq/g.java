package hq;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e2;

/* loaded from: classes10.dex */
public final class g extends e2 {

    /* renamed from: a */
    public final /* synthetic */ i f264319a;

    public g(i iVar) {
        this.f264319a = iVar;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        RecyclerView recyclerView;
        i iVar = this.f264319a;
        if (iVar.f264328m != -1 || (recyclerView = iVar.f264323h) == null) {
            return;
        }
        recyclerView.post(new e(iVar));
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        RecyclerView recyclerView;
        i iVar = this.f264319a;
        if (iVar.f264328m != -1 || (recyclerView = iVar.f264323h) == null) {
            return;
        }
        recyclerView.post(new f(iVar));
    }
}
