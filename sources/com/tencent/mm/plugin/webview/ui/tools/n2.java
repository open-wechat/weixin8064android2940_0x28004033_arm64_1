package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f175789d;

    public n2(SDKOAuthUI sDKOAuthUI) {
        this.f175789d = sDKOAuthUI;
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
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SDKOAuthUI sDKOAuthUI = this.f175789d;
        r2 r2Var = sDKOAuthUI.f173669n;
        r2Var.f176647h = r2Var.getItem(i16).f412615d;
        sDKOAuthUI.f173669n.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
