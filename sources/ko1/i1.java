package ko1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheSubListUI f292040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f292041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean[] f292042f;

    public i1(CleanCacheSubListUI cleanCacheSubListUI, List list, boolean[] zArr) {
        this.f292040d = cleanCacheSubListUI;
        this.f292041e = list;
        this.f292042f = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CleanCacheSubListUI cleanCacheSubListUI = this.f292040d;
        g1 g1Var = cleanCacheSubListUI.f90292f;
        if (g1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        List dataList = this.f292041e;
        kotlin.jvm.internal.o.f(dataList, "$dataList");
        boolean[] checkList = this.f292042f;
        kotlin.jvm.internal.o.g(checkList, "checkList");
        g1Var.f292013d = dataList;
        g1Var.f292014e = checkList;
        g1Var.notifyDataSetChanged();
        RecyclerView recyclerView = cleanCacheSubListUI.f90291e;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        recyclerView.setVisibility(0);
        View view = cleanCacheSubListUI.f90293g;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI$loadAppBrandList$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI$loadAppBrandList$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
