package sh1;

import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.ui.tools.k7;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356261d;

    public i3(SelectContactUI selectContactUI) {
        this.f356261d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int[] iArr = SelectContactUI.f87428y;
        SelectContactUI selectContactUI = this.f356261d;
        selectContactUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "showSearchView", null);
        com.tencent.mm.plugin.backup.roambackup.z1.b(com.tencent.mm.plugin.backup.roambackup.z1.f87555a, selectContactUI.f87445x, 2L, null, 4, null);
        oh5.g gVar = selectContactUI.f87441t;
        selectContactUI.addSearchMenu(true, (k7) ((oh5.n) gVar).getValue());
        ((k7) ((oh5.n) gVar).getValue()).c(true);
        ListView listView = selectContactUI.f87430f;
        if (listView == null) {
            kotlin.jvm.internal.o.o("searchResultLv");
            throw null;
        }
        listView.setVisibility(0);
        RelativeLayout relativeLayout = selectContactUI.f87429e;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("mainContentRl");
            throw null;
        }
        relativeLayout.setVisibility(8);
        ListView listView2 = selectContactUI.f87430f;
        if (listView2 == null) {
            kotlin.jvm.internal.o.o("searchResultLv");
            throw null;
        }
        d3 d3Var = selectContactUI.f87442u;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "showSearchView, create new SearchResultAdapter", null);
            d3Var = new d3(new q3(selectContactUI), new s3(selectContactUI));
            selectContactUI.f87442u = d3Var;
        }
        listView2.setAdapter((ListAdapter) d3Var);
        ListView listView3 = selectContactUI.f87430f;
        if (listView3 == null) {
            kotlin.jvm.internal.o.o("searchResultLv");
            throw null;
        }
        listView3.setOnItemClickListener(new t3(selectContactUI));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
