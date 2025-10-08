package com.tencent.mm.ui.tipsbar;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements s2 {

    /* renamed from: d */
    public final /* synthetic */ ChatTipsBarGroup f196706d;

    public b(ChatTipsBarGroup chatTipsBarGroup) {
        this.f196706d = chatTipsBarGroup;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView rv5, MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rv5);
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent e16) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        ChatTipsBarGroup chatTipsBarGroup = this.f196706d;
        chatTipsBarGroup.f196699p.f196713d[0] = (int) e16.getRawX();
        chatTipsBarGroup.f196699p.f196713d[1] = (int) e16.getRawY();
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
