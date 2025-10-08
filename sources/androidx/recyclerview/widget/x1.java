package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7972d;

    public x1(RecyclerView recyclerView) {
        this.f7972d = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f7972d;
        k2 k2Var = recyclerView.S;
        if (k2Var != null) {
            k2Var.s();
        }
        recyclerView.E1 = false;
    }
}
