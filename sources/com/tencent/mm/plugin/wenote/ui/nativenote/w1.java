package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w1 extends yl4.a {

    /* renamed from: d */
    public final /* synthetic */ NoteEditorUI f178091d;

    public w1(NoteEditorUI noteEditorUI) {
        this.f178091d = noteEditorUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/adapter/NoteRecyclerViewAbstractScroller", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/adapter/NoteRecyclerViewAbstractScroller", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        if (recyclerView.getLayoutManager() != null) {
            NoteEditorUI noteEditorUI = this.f178091d;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) noteEditorUI.f177946o.getLayoutManager();
            View childAt = linearLayoutManager.getChildAt(0);
            if (childAt != null) {
                noteEditorUI.W = childAt.getTop();
                noteEditorUI.V = linearLayoutManager.getPosition(childAt);
            }
        }
    }
}
