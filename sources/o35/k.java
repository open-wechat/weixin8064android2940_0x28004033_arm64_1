package o35;

import androidx.recyclerview.widget.RecyclerView;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f316397d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f316398e;

    public k(o oVar, RecyclerView recyclerView) {
        this.f316397d = oVar;
        this.f316398e = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean;
        o oVar = this.f316397d;
        o.a(oVar);
        o.b(this.f316397d, true, "recyclerView.first.post", 0L, 4, null);
        WeakHashMap weakHashMap = o1.f235921a;
        RecyclerView recyclerView = this.f316398e;
        if (a1.b(recyclerView)) {
            recyclerView.addOnAttachStateChangeListener(new j(recyclerView, oVar));
            return;
        }
        g gVar = oVar.f316414l;
        if (gVar != null && (atomicBoolean = gVar.f316391n) != null) {
            atomicBoolean.set(true);
        }
        oVar.f316408f.removeCallbacksAndMessages(null);
    }
}
