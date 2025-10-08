package e75;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f219575d;

    public d(e eVar) {
        this.f219575d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        RecyclerView recyclerView;
        e eVar = this.f219575d;
        boolean z16 = true;
        if (eVar.f219595z) {
            RecyclerView recyclerView2 = eVar.f219584o;
            if (recyclerView2 != null) {
                recyclerView2.scrollBy(0, -eVar.B);
            }
            eVar.f219577e.postDelayed(this, 25L);
        } else if (eVar.A) {
            RecyclerView recyclerView3 = eVar.f219584o;
            if (recyclerView3 != null) {
                recyclerView3.scrollBy(0, eVar.B);
            }
            eVar.f219577e.postDelayed(this, 25L);
        } else {
            z16 = false;
        }
        if (!z16 || (cVar = eVar.D) == null || (recyclerView = eVar.f219584o) == null) {
            return;
        }
        Rect rect = f.f219596a;
        eVar.e(f.a(recyclerView, cVar.f219573a, cVar.f219574b));
    }
}
