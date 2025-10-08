package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y1 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f132903d;

    /* renamed from: e */
    public final /* synthetic */ MMGameWebTabUI f132904e;

    public y1(MMGameWebTabUI mMGameWebTabUI, ViewGroup viewGroup) {
        this.f132904e = mMGameWebTabUI;
        this.f132903d = viewGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/MMGameWebTabUI$8", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        if ((view2.getTag() instanceof String) && "game_float_view_tag".equalsIgnoreCase((String) view2.getTag())) {
            ViewGroup viewGroup = this.f132903d;
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            m2.j("MicroMsg.MMGameWebTabUI", "float page index2:%d", Integer.valueOf(iIndexOfChild));
            if (iIndexOfChild >= 0) {
                MMGameWebTabUI mMGameWebTabUI = this.f132904e;
                viewGroup.removeView(mMGameWebTabUI.f132777i);
                viewGroup.addView(mMGameWebTabUI.f132777i, iIndexOfChild - 1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/MMGameWebTabUI$8", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/MMGameWebTabUI$8", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/MMGameWebTabUI$8", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
