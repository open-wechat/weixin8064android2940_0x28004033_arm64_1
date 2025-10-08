package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7953d;

    public w1(RecyclerView recyclerView) {
        this.f7953d = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f7953d;
        if (!recyclerView.f7595z || recyclerView.isLayoutRequested()) {
            return;
        }
        if (!recyclerView.f7589x) {
            recyclerView.requestLayout();
        } else if (recyclerView.C) {
            recyclerView.B = true;
        } else {
            recyclerView.U();
        }
    }
}
