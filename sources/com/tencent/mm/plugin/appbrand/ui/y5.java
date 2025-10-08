package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class y5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandOpenWeRunSettingUI f85117d;

    public y5(AppBrandOpenWeRunSettingUI appBrandOpenWeRunSettingUI) {
        this.f85117d = appBrandOpenWeRunSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandOpenWeRunSettingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m14.g.a(13);
        AppBrandOpenWeRunSettingUI appBrandOpenWeRunSettingUI = this.f85117d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(appBrandOpenWeRunSettingUI, appBrandOpenWeRunSettingUI.getString(R.string.f46545yv), appBrandOpenWeRunSettingUI.getString(R.string.iwq), true, true, null);
        appBrandOpenWeRunSettingUI.f84153n = r3VarP;
        r3VarP.show();
        rg0.j1.n().f345592b.a(30, appBrandOpenWeRunSettingUI);
        LinkedList linkedList = new LinkedList();
        linkedList.add("gh_43f2581f6fd6");
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(1);
        rg0.j1.n().f345592b.g((com.tencent.mm.modelbase.n1) ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).aa(1, linkedList, linkedList2, "", ""));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandOpenWeRunSettingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
