package sz0;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;
import java.util.ArrayList;
import wq4.dw2;

/* loaded from: classes8.dex */
public class l0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendFriendUI f359746d;

    public l0(RecommendFriendUI recommendFriendUI) {
        this.f359746d = recommendFriendUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/RecommendFriendUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RecommendFriendUI recommendFriendUI = this.f359746d;
        if (recommendFriendUI.f68937o) {
            c0 c0Var = recommendFriendUI.f68931f;
            recommendFriendUI.L6(c0Var.f359716g ? ((dw2) c0Var.f359715f.get(i16)).f397702d : 0);
        } else {
            c0 c0Var2 = recommendFriendUI.f68931f;
            if (i16 >= 0) {
                boolean[] zArr = c0Var2.f359717h;
                if (i16 < zArr.length) {
                    zArr[i16] = !zArr[i16];
                    c0Var2.notifyDataSetChanged();
                }
            } else {
                c0Var2.getClass();
            }
            if (recommendFriendUI.f68931f.a().length > 0) {
                recommendFriendUI.showOptionMenu(true);
            } else {
                recommendFriendUI.showOptionMenu(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/RecommendFriendUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
