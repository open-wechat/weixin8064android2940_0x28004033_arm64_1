package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f174802d;

    /* renamed from: e */
    public final /* synthetic */ k1 f174803e;

    public j1(k1 k1Var, int i16) {
        this.f174803e = k1Var;
        this.f174802d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataUI$AppDataAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d1 d1Var = this.f174803e.f175533h.f173611v;
        d1Var.f174026i = this.f174802d;
        c1 c1Var = d1Var.f174020c;
        if (c1Var != null) {
            c1Var.notifyDataSetChanged();
        }
        Context context = d1Var.f174019b;
        if (context != null && (view2 = d1Var.f174022e) != null) {
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(d1Var.f174022e);
            }
            d1Var.f174018a = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 3);
            d1Var.a(context);
            d1Var.f174018a.s(d1Var.f174022e);
        }
        d1Var.f174018a.A();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataUI$AppDataAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
