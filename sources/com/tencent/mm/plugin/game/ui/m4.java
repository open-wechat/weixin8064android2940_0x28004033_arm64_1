package com.tencent.mm.plugin.game.ui;

import android.view.View;
import android.widget.AbsListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class m4 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f133032d;

    public m4(GameLibraryUI gameLibraryUI) {
        this.f133032d = gameLibraryUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        String str = "(Landroid/widget/AbsListView;I)V";
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            GameLibraryUI gameLibraryUI = this.f133032d;
            if (!gameLibraryUI.f132482u || gameLibraryUI.f132480s) {
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            }
            View view = gameLibraryUI.f132483v;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gameLibraryUI.L6();
            str = "(Landroid/widget/AbsListView;I)V";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI$8", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", str);
    }
}
