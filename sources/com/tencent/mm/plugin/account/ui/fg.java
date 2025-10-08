package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class fg implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f69539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69540e;

    public fg(RegSetInfoUI regSetInfoUI, String[] strArr) {
        this.f69540e = regSetInfoUI;
        this.f69539d = strArr;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegSetInfoUI$22", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RegSetInfoUI regSetInfoUI = this.f69540e;
        tw4.d5 d5Var = regSetInfoUI.f69320J;
        if (d5Var != null) {
            d5Var.dismiss();
            regSetInfoUI.f69320J = null;
        }
        regSetInfoUI.f69322f.setText(this.f69539d[i16]);
        regSetInfoUI.f69322f.postDelayed(new eg(this), 50L);
        regSetInfoUI.f69332s.setText(regSetInfoUI.getString(R.string.hxy));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegSetInfoUI$22", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
