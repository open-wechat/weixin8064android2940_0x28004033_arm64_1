package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f1 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142307d;

    public f1(s1 s1Var) {
        this.f142307d = s1Var;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$childListener$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        s1 s1Var = this.f142307d;
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onChildViewAdded", null);
        s1.B3(s1Var, view2);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$childListener$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$childListener$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        s1 s1Var = this.f142307d;
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onChildViewRemoved", null);
        s1.C3(s1Var, view2);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$childListener$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
