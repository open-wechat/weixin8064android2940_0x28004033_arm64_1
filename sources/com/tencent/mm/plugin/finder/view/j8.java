package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingEditView f124426d;

    /* renamed from: e */
    public final /* synthetic */ String f124427e;

    public j8(FinderExtendReadingEditView finderExtendReadingEditView, String str) {
        this.f124426d = finderExtendReadingEditView;
        this.f124427e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$checkEnableAdd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f124426d.f123249d;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("onAddListener");
            throw null;
        }
        lVar.invoke(this.f124427e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$checkEnableAdd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
