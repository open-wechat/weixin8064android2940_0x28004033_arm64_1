package com.tencent.mm.plugin.component.editor;

import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d1 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91127d;

    public d1(EditorUI editorUI) {
        this.f91127d = editorUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            PopupWindow popupWindow = wp1.s.h().f394215r;
            wp1.s.h().x(popupWindow != null && popupWindow.isShowing());
            PopupWindow popupWindow2 = wp1.s.h().f394218u;
            wp1.s.h().z(popupWindow2 != null && popupWindow2.isShowing());
            wp1.s.h().E(false, 50L);
        } else if (i16 == 1) {
            wp1.s.h().n();
            wp1.s.h().p();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        LinearLayout linearLayout;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        if (i17 > 30) {
            wp1.s.h().n();
            wp1.s.h().p();
        }
        wp1.e eVarL = wp1.s.h().l();
        EditorUI editorUI = this.f91127d;
        if ((editorUI.f91088t || ((linearLayout = editorUI.f91078g) != null && linearLayout.getVisibility() == 0)) && eVarL.a() == 2 && wp1.t.b(recyclerView, eVarL.f394178a) == null) {
            editorUI.S6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
