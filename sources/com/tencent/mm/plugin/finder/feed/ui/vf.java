package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiAddGuideUI f104822d;

    public vf(FinderPoiAddGuideUI finderPoiAddGuideUI) {
        this.f104822d = finderPoiAddGuideUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderPoiAddGuideUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPoiAddGuideUI finderPoiAddGuideUI = this.f104822d;
        if (finderPoiAddGuideUI.f103709v) {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_FROM_GUIDE", true);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).xg(finderPoiAddGuideUI, intent, 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiAddGuideUI", "licence is not check", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderPoiAddGuideUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
