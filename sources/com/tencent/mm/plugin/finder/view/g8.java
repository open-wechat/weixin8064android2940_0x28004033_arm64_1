package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingEditView f124238d;

    public g8(FinderExtendReadingEditView finderExtendReadingEditView) {
        this.f124238d = finderExtendReadingEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f124238d.f123250e;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
