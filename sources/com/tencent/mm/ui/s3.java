package com.tencent.mm.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s3 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f196575d;

    public s3(Activity activity) {
        this.f196575d = activity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/Edge2EdgeHelper$immersiveNativeNavigationBar$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        boolean z16 = false;
        if (view2 != null && view2.getId() == 16908336) {
            z16 = true;
        }
        if (z16) {
            view2.setScaleX(0.0f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Edge2EdgeHelper", "change navigationBarBackground scaleX to 0 for [" + this.f196575d.getClass().getSimpleName() + ']', null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/Edge2EdgeHelper$immersiveNativeNavigationBar$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/Edge2EdgeHelper$immersiveNativeNavigationBar$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/Edge2EdgeHelper$immersiveNativeNavigationBar$1", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
