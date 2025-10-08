package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderExtendReadingView f124665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f124666e;

    public n8(FinderExtendReadingView finderExtendReadingView, String str) {
        this.f124665d = finderExtendReadingView;
        this.f124666e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingView$setSuccState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f124665d.f123260e;
        if (lVar != null) {
            lVar.invoke(this.f124666e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView$setSuccState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
