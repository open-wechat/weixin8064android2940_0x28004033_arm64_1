package w42;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f388888d;

    /* renamed from: e */
    public final /* synthetic */ j f388889e;

    public i(j jVar, RecyclerView recyclerView) {
        this.f388889e = jVar;
        this.f388888d = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f388888d;
        if (recyclerView.getItemAnimator() != null) {
            recyclerView.getItemAnimator().p(new h(this));
            return;
        }
        j jVar = this.f388889e;
        jVar.f388891b = false;
        jVar.f388890a.requestLayout();
    }
}
