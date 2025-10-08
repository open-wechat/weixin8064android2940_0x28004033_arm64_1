package h42;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f258937d;

    public m(n nVar) {
        this.f258937d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f258937d;
        RecyclerView recyclerView = nVar.f258949m;
        if (recyclerView != null) {
            nVar.g(recyclerView, 7);
            nVar.g(recyclerView, 5);
        }
    }
}
