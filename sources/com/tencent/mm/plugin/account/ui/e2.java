package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69495d;

    public e2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69495d = inviteMMFBFriendsUI;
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
        ie0.a.b("com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69495d;
        if (inviteMMFBFriendsUI.f69042f.t().length >= 50) {
            tw4.e1.i(inviteMMFBFriendsUI, R.string.c8m, R.string.yv);
            ie0.a.h(this, "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        p2 p2Var = inviteMMFBFriendsUI.f69042f;
        int headerViewsCount = i16 - inviteMMFBFriendsUI.f69041e.getHeaderViewsCount();
        if (headerViewsCount >= 0) {
            boolean[] zArr = p2Var.f69754p;
            if (headerViewsCount < zArr.length) {
                zArr[headerViewsCount] = !zArr[headerViewsCount];
                p2Var.notifyDataSetChanged();
            }
        } else {
            p2Var.getClass();
        }
        if (inviteMMFBFriendsUI.f69042f.t().length > 0) {
            inviteMMFBFriendsUI.showOptionMenu(true);
        } else {
            inviteMMFBFriendsUI.showOptionMenu(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
