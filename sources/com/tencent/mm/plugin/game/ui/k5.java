package com.tencent.mm.plugin.game.ui;

import android.widget.AbsListView;
import com.tencent.mm.ui.q9;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class k5 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMessageUI f133008d;

    public k5(GameMessageUI gameMessageUI) {
        this.f133008d = gameMessageUI;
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
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameMessageUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameMessageUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            GameMessageUI gameMessageUI = this.f133008d;
            b5 b5Var = gameMessageUI.f132501m;
            int i17 = b5Var.f132616s;
            int i18 = b5Var.f132617t;
            if (!(i17 >= i18)) {
                if (i17 >= i18) {
                    q9 q9Var = b5Var.f196428h;
                    if (q9Var != null) {
                        q9Var.b(null);
                    }
                } else {
                    int i19 = i17 + 15;
                    b5Var.f132616s = i19;
                    if (i19 > i18) {
                        b5Var.f132616s = i18;
                    }
                }
                gameMessageUI.f132501m.onNotifyChange(null, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
