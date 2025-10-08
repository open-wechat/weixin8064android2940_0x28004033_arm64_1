package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177997d;

    public g(NoteEditorUI noteEditorUI) {
        this.f177997d = noteEditorUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$13", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            PopupWindow popupWindow = ul4.u.h().f374121r;
            ul4.u.h().A(popupWindow != null && popupWindow.isShowing());
            PopupWindow popupWindow2 = ul4.u.h().f374124u;
            ul4.u.h().C(popupWindow2 != null && popupWindow2.isShowing());
            ul4.u.h().I(false, 50L);
        } else if (i16 == 1) {
            ul4.u.h().n();
            ul4.u.h().p();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$13", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        FrameLayout frameLayout;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$13", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        if (i17 > 30) {
            ul4.u.h().n();
            ul4.u.h().p();
        }
        ul4.e eVarL = ul4.u.h().l();
        NoteEditorUI noteEditorUI = this.f177997d;
        if ((noteEditorUI.P || ((frameLayout = noteEditorUI.f177950q) != null && frameLayout.getVisibility() == 0)) && eVarL.a() == 2 && ul4.v.b(recyclerView, eVarL.f374081a) == null) {
            noteEditorUI.e7();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$13", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
