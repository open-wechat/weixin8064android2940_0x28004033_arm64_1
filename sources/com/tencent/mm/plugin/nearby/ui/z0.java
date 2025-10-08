package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143402e;

    public z0(NearbySayHiListUI nearbySayHiListUI, View view) {
        this.f143402e = nearbySayHiListUI;
        this.f143401d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbySayHiListUI nearbySayHiListUI = this.f143402e;
        int i16 = nearbySayHiListUI.f143286h + 8;
        nearbySayHiListUI.f143286h = i16;
        n1 n1Var = nearbySayHiListUI.f143284f;
        n1Var.c();
        n1Var.f143360p = i16;
        n1Var.q();
        if (nearbySayHiListUI.f143287i <= nearbySayHiListUI.f143286h) {
            nearbySayHiListUI.f143285g.removeFooterView(this.f143401d);
            int i17 = nearbySayHiListUI.f143286h;
        }
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(7L);
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
