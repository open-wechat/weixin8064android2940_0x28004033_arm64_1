package sh1;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PopupWindow f356402e;

    public u3(SelectContactUI selectContactUI, PopupWindow popupWindow) {
        this.f356401d = selectContactUI;
        this.f356402e = popupWindow;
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
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$showSortPopWindow$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        com.tencent.mm.plugin.backup.roambackup.z1 z1Var = com.tencent.mm.plugin.backup.roambackup.z1.f87555a;
        SelectContactUI selectContactUI = this.f356401d;
        com.tencent.mm.plugin.backup.roambackup.z1.b(z1Var, selectContactUI.f87445x, 4L, null, 4, null);
        ph1.u uVar = selectContactUI.f87443v;
        kotlin.jvm.internal.o.d(uVar);
        uVar.onSortTypeChanged(i16);
        ph1.u uVar2 = selectContactUI.f87443v;
        kotlin.jvm.internal.o.d(uVar2);
        String sortTypeDescription = uVar2.getSortTypeDescription();
        TextView textView = selectContactUI.f87431g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("sortTypeTv");
            throw null;
        }
        textView.setText(sortTypeDescription);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "change sort type to position=" + i16 + ", desc=" + sortTypeDescription, null);
        this.f356402e.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$showSortPopWindow$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
