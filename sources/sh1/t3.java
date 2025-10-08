package sh1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356394d;

    public t3(SelectContactUI selectContactUI) {
        this.f356394d = selectContactUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SelectContactUI selectContactUI = this.f356394d;
        d3 d3Var = selectContactUI.f87442u;
        com.tencent.mm.ui.contact.item.d item = d3Var != null ? d3Var.getItem(i16) : null;
        if (item == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "try to toggle selection of " + item.f193927r, null);
        ph1.u uVar = selectContactUI.f87443v;
        if (uVar != null) {
            uVar.toggleSelected(item.f193927r);
        }
        SelectContactUI.K6(selectContactUI);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
