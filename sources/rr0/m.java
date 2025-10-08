package rr0;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f348672d;

    public m(q qVar) {
        this.f348672d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f348672d;
        RecyclerView recyclerView = qVar.f348678e.getRecyclerView();
        qVar.getClass();
        recyclerView.requestLayout();
        recyclerView.C0();
        recyclerView.invalidate();
    }
}
