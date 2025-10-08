package qt2;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final List f339774d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f339775e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f339776f;

    /* renamed from: g, reason: collision with root package name */
    public String f339777g;

    public c6(RecyclerView recyclerView, a6 a6Var) {
        this.f339775e = new WeakReference(recyclerView);
        this.f339776f = new WeakReference(a6Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference;
        a6 a6Var;
        WeakReference weakReference2 = this.f339775e;
        if (weakReference2 == null || (weakReference = this.f339776f) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SmartGalleryUI", "update search ui, ref is null, return.", null);
            return;
        }
        List list = this.f339774d;
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SmartGalleryUI", "update search ui, data is null.", null);
            return;
        }
        RecyclerView recyclerView = (RecyclerView) weakReference2.get();
        if (recyclerView == null || (a6Var = (a6) weakReference.get()) == null) {
            return;
        }
        recyclerView.setAdapter(a6Var);
        a6Var.f339730g = this.f339777g;
        ArrayList arrayList = (ArrayList) a6Var.f339728e;
        arrayList.clear();
        arrayList.addAll(list);
        a6Var.notifyDataSetChanged();
    }
}
