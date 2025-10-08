package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FInderPoiMediaLbsListUI f96132d;

    public a(FInderPoiMediaLbsListUI fInderPoiMediaLbsListUI) {
        this.f96132d = fInderPoiMediaLbsListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FInderPoiMediaLbsListUI.T;
        this.f96132d.h7();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
