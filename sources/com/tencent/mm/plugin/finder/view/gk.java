package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kk f124258d;

    public gk(kk kkVar) {
        this.f124258d = kkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderTipsBubbleWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk kkVar = this.f124258d;
        hk hkVar = kkVar.f124505d;
        if (hkVar != null) {
            kkVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "tips click", null);
            ((g52.a) hkVar).f236147a.invoke();
        }
        kkVar.dismiss();
        View contentView = kkVar.getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new jk(kkVar.f124515n));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderTipsBubbleWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
