package j04;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f275475d;

    public t(g0 g0Var) {
        this.f275475d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f2 f2Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        SnsMethodCalculate.markStartTimeMs("access$select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0Var = this.f275475d;
        g0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        Object tag = view.getTag(R.id.n6f);
        if (tag instanceof Integer) {
            int iIntValue = ((Number) tag).intValue();
            SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            if (iIntValue >= g0Var.getItemCount()) {
                SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                f2Var = null;
            } else {
                f2 f2Var2 = (f2) g0Var.J().get(iIntValue);
                SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                f2Var = f2Var2;
            }
            if (f2Var == null) {
                SnsMethodCalculate.markEndTimeMs("select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            } else {
                int iIndexOf = g0Var.M().indexOf(f2Var);
                boolean z16 = true;
                if (iIndexOf == -1) {
                    if (g0Var.M().size() < g0Var.f275414g) {
                        g0Var.M().add(f2Var);
                        g0Var.M().size();
                        z16 = false;
                    }
                    g0Var.notifyItemChanged(iIntValue);
                } else if (iIndexOf != -1) {
                    SnsMethodCalculate.markStartTimeMs("removeSelectedItemWithNotifyChanged", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                    if (iIndexOf < 0) {
                        SnsMethodCalculate.markEndTimeMs("removeSelectedItemWithNotifyChanged", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        int size = g0Var.M().size();
                        while (iIndexOf < size) {
                            int iK = g0Var.K((f2) g0Var.M().get(iIndexOf));
                            if (iK != -1) {
                                arrayList2.add(Integer.valueOf(iK));
                            }
                            iIndexOf++;
                        }
                        if (g0Var.M().remove(f2Var) && !g0Var.M().contains(f2Var)) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                g0Var.notifyItemChanged(((Number) it.next()).intValue());
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("removeSelectedItemWithNotifyChanged", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                    }
                    z16 = false;
                }
                if (z16) {
                    di5.a aVar = g0Var.f275425u;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    j jVar = g0Var.f275421q;
                    if (jVar != null) {
                        int size2 = g0Var.M().size();
                        SnsMethodCalculate.markStartTimeMs("onSelectItemChanged", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$3");
                        int i16 = SnsAlbumPickerUI.I;
                        SnsMethodCalculate.markStartTimeMs("access$updateNextButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                        ((j1) jVar).f275441a.c7(size2);
                        SnsMethodCalculate.markEndTimeMs("access$updateNextButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                        SnsMethodCalculate.markEndTimeMs("onSelectItemChanged", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$3");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("access$select", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$2");
    }
}
