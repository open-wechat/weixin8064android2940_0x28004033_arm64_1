package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104394d;

    public i8(FinderLiveBizListUI finderLiveBizListUI) {
        this.f104394d = finderLiveBizListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveBizListUI finderLiveBizListUI = this.f104394d;
        finderLiveBizListUI.getContext().startActivityForResult(new Intent(finderLiveBizListUI, (Class<?>) FinderLiveBizSearchUI.class), 5);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
