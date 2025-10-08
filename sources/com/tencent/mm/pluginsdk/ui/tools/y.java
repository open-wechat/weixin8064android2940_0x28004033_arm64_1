package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f181511d;

    public y(z zVar) {
        this.f181511d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultNotSetItemConvert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppChooserUI appChooserUI = this.f181511d.f181535e;
        appChooserUI.f180909r = appChooserUI.f180903m;
        appChooserUI.f180906p.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultNotSetItemConvert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
