package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d1 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f132820d;

    /* renamed from: e */
    public final /* synthetic */ GameWebTabUI f132821e;

    public d1(GameWebTabUI gameWebTabUI, ViewGroup viewGroup) {
        this.f132821e = gameWebTabUI;
        this.f132820d = viewGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameWebTabUI$10", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        if ((view2.getTag() instanceof String) && "game_float_view_tag".equalsIgnoreCase((String) view2.getTag())) {
            ViewGroup viewGroup = this.f132820d;
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            m2.j("MicroMsg.GameWebTabUI", "float page index2:%d", Integer.valueOf(iIndexOfChild));
            if (iIndexOfChild >= 0) {
                GameWebTabUI gameWebTabUI = this.f132821e;
                viewGroup.removeView(gameWebTabUI.f132758n);
                viewGroup.addView(gameWebTabUI.f132758n, iIndexOfChild - 1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameWebTabUI$10", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameWebTabUI$10", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameWebTabUI$10", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
