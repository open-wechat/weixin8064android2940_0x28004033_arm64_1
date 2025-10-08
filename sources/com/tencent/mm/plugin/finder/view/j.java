package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f124412d;

    public j(m mVar) {
        this.f124412d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogWrapper$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f124412d.f124600i.reload();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogWrapper$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
