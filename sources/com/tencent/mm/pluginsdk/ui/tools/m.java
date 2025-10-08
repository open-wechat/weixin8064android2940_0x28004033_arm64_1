package com.tencent.mm.pluginsdk.ui.tools;

import android.content.pm.ResolveInfo;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181322d;

    public m(AppChooserUI appChooserUI) {
        this.f181322d = appChooserUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        com.tencent.mm.pluginsdk.ui.otherway.v vVar;
        ResolveInfo resolveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AppChooserUI appChooserUI = this.f181322d;
        a0 a0Var = appChooserUI.f180899f;
        if (a0Var != null) {
            appChooserUI.B = a0Var.getItem(i16);
            appChooserUI.f180899f.notifyDataSetChanged();
            d0 d0Var = appChooserUI.Q;
            if (d0Var != null && d0Var.f181116b.isShowing()) {
                com.tencent.mm.pluginsdk.ui.otherway.v vVar2 = appChooserUI.B;
                if (vVar2 == null || !vVar2.f180595h || (vVar2.f180598n && (vVar2.f180596i || appChooserUI.I >= appChooserUI.f180897J))) {
                    appChooserUI.Q.a(true);
                } else {
                    appChooserUI.Q.a(false);
                }
            }
            if ((appChooserUI.f180918z == 6 || appChooserUI.f180912u == 2) && (vVar = appChooserUI.B) != null && (resolveInfo = vVar.f180591d) != null) {
                appChooserUI.O6(-1, resolveInfo.activityInfo.packageName, false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 4, appChooserUI.B.f180591d.activityInfo.packageName);
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
