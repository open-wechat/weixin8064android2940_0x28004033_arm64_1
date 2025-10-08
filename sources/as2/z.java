package as2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f9009d;

    public z(ForceNotifyListUI forceNotifyListUI) {
        this.f9009d = forceNotifyListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ForceNotifyListUI forceNotifyListUI = this.f9009d;
        m2.j(forceNotifyListUI.f129139e, "[onCreate] load size=" + forceNotifyListUI.f129144m.size(), null);
        s sVar = forceNotifyListUI.f129141g;
        kotlin.jvm.internal.o.d(sVar);
        sVar.notifyDataSetChanged();
        View view = forceNotifyListUI.f129142h;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onCreate$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onCreate$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!forceNotifyListUI.f129144m.isEmpty()) {
            RecyclerView recyclerView = forceNotifyListUI.f129140f;
            kotlin.jvm.internal.o.d(recyclerView);
            recyclerView.setVisibility(0);
            return;
        }
        RecyclerView recyclerView2 = forceNotifyListUI.f129140f;
        kotlin.jvm.internal.o.d(recyclerView2);
        recyclerView2.setVisibility(8);
        View view2 = forceNotifyListUI.f129143i;
        kotlin.jvm.internal.o.d(view2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onCreate$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$onCreate$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
