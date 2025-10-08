package o35;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f316383d;

    public f(r rVar) {
        this.f316383d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.f316383d;
        RecyclerView recyclerView = rVar.f316419a;
        WeakHashMap weakHashMap = o1.f235921a;
        boolean zB = a1.b(recyclerView);
        String str = rVar.f316420b;
        RecyclerView recyclerView2 = rVar.f316419a;
        if (zB) {
            m2.j(str, "[doOnAttach] " + recyclerView2.getContext(), null);
            recyclerView2.setRecycledViewPool(rVar.f316424f);
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.setItemPrefetchEnabled(false);
            }
        } else {
            recyclerView.addOnAttachStateChangeListener(new d(recyclerView, rVar));
        }
        if (a1.b(recyclerView2)) {
            recyclerView2.addOnAttachStateChangeListener(new e(recyclerView2, rVar));
            return;
        }
        Iterator it = x.b(recyclerView2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            h3 h3Var = (h3) it.next();
            View itemView = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            r.a(rVar, itemView);
            View itemView2 = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            rVar.c(itemView2, true);
        }
        rVar.f316423e.clear();
        int[] iArrB = rVar.b();
        int i16 = iArrB[0];
        m2.j(str, "[doOnDetach] " + ph5.z.s0(iArrB) + " hitRate=" + fi5.d.b((i16 * 100.0f) / (1 < i16 + iArrB[1] ? r1 : 1)) + '%', null);
        HashMap map = r.f316418h;
        c2 adapter = recyclerView2.getAdapter();
        map.remove(Integer.valueOf(adapter != null ? adapter.hashCode() : 0));
    }
}
