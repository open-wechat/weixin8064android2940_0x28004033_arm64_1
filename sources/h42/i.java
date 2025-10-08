package h42;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f258928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f258929e;

    public i(n nVar, RecyclerView recyclerView) {
        this.f258928d = nVar;
        this.f258929e = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f258928d;
        nVar.getClass();
        new h(nVar).onScrollStateChanged(this.f258929e, 4);
    }
}
