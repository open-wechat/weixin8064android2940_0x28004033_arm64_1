package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f173826d;

    /* renamed from: e */
    public final /* synthetic */ c1 f173827e;

    public a1(c1 c1Var, int i16) {
        this.f173827e = c1Var;
        this.f173826d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataBottomSheetUI$RecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f173827e;
        c1Var.f173976d.f174025h.setValue(Integer.valueOf(this.f173826d));
        c1Var.notifyDataSetChanged();
        c1Var.f173976d.f174018a.z();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataBottomSheetUI$RecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
