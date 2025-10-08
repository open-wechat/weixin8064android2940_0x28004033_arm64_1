package sh1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class r4 implements a4 {

    /* renamed from: a */
    public final /* synthetic */ SelectPackageUI f356377a;

    public r4(SelectPackageUI selectPackageUI) {
        this.f356377a = selectPackageUI;
    }

    public void a(int i16) {
        SelectPackageUI selectPackageUI = this.f356377a;
        RecyclerView recyclerView = selectPackageUI.f87449g;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("packageRecyclerView");
            throw null;
        }
        recyclerView.e1();
        RecyclerView recyclerView2 = selectPackageUI.f87449g;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("packageRecyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$onCreate$3", "onItemExpand", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$onCreate$3", "onItemExpand", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
