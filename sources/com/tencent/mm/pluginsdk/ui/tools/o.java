package com.tencent.mm.pluginsdk.ui.tools;

import android.content.pm.ResolveInfo;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181349d;

    public o(AppChooserUI appChooserUI) {
        this.f181349d = appChooserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ResolveInfo resolveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppChooserUI appChooserUI = this.f181349d;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = appChooserUI.f180909r;
        rg0.j1.u().d().w(AppChooserUI.L6(274528, appChooserUI.H, appChooserUI.f180912u), (vVar == appChooserUI.f180903m || (resolveInfo = vVar.f180591d) == null) ? "" : resolveInfo.activityInfo.packageName);
        f.j(appChooserUI.H, appChooserUI.f180912u);
        appChooserUI.f180910s = false;
        appChooserUI.f180904n.o();
        appChooserUI.f180900g.o();
        com.tencent.mm.pluginsdk.ui.otherway.v vVar2 = appChooserUI.f180909r;
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).da(4, appChooserUI.A, vVar2 == appChooserUI.f180903m ? appChooserUI.getString(R.string.sz) : vVar2.f180592e.toString(), appChooserUI.H);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
