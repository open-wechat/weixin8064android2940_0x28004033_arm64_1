package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppChooserUI f181268d;

    public j(AppChooserUI appChooserUI) {
        this.f181268d = appChooserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppChooserUI appChooserUI = this.f181268d;
        appChooserUI.f180904n.o();
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).da(5, appChooserUI.A, "", appChooserUI.H);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
