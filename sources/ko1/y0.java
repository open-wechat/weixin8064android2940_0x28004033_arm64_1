package ko1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ io1.n f292550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f292551f;

    public y0(CleanCacheNewUI cleanCacheNewUI, io1.n nVar, View view) {
        this.f292549d = cleanCacheNewUI;
        this.f292550e = nVar;
        this.f292551f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f292549d.isDestroyed()) {
            return;
        }
        CleanCacheNewUI cleanCacheNewUI = this.f292549d;
        io1.n nVar = this.f292550e;
        cleanCacheNewUI.f90277p = nVar.f271607a;
        cleanCacheNewUI.f90278q = nVar.f271608b;
        cleanCacheNewUI.f90282u = nVar.f271609c;
        ho1.k0 k0Var = cleanCacheNewUI.f90274m;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("session");
            throw null;
        }
        synchronized (k0Var) {
            k0Var.f263683j = nVar.f271607a;
            k0Var.f263684k = nVar.f271608b;
            k0Var.f263688o = nVar.f271609c;
        }
        k0 k0Var2 = this.f292549d.f90269e;
        if (k0Var2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        k0Var2.y();
        RecyclerView recyclerView = this.f292549d.f90270f;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        recyclerView.setVisibility(0);
        View view = this.f292551f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$loadOriginalMediaData$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$loadOriginalMediaData$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
