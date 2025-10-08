package as2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f8915d;

    public b0(ForceNotifyListUI forceNotifyListUI) {
        this.f8915d = forceNotifyListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ForceNotifyListUI forceNotifyListUI = this.f8915d;
        if (!forceNotifyListUI.f129144m.isEmpty()) {
            RecyclerView recyclerView = forceNotifyListUI.f129140f;
            kotlin.jvm.internal.o.d(recyclerView);
            recyclerView.setVisibility(0);
            s sVar = forceNotifyListUI.f129141g;
            kotlin.jvm.internal.o.d(sVar);
            sVar.notifyDataSetChanged();
            return;
        }
        RecyclerView recyclerView2 = forceNotifyListUI.f129140f;
        kotlin.jvm.internal.o.d(recyclerView2);
        recyclerView2.setVisibility(8);
        View view = forceNotifyListUI.f129143i;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onNotifyChange$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onNotifyChange$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
