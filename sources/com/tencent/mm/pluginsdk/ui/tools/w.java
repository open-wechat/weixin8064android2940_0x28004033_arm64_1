package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.otherway.v f181476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f181477e;

    public w(x xVar, com.tencent.mm.pluginsdk.ui.otherway.v vVar) {
        this.f181477e = xVar;
        this.f181476d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultInfoItemConvert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppChooserUI appChooserUI = this.f181477e.f181499e;
        appChooserUI.f180909r = this.f181476d;
        appChooserUI.f180906p.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultInfoItemConvert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
