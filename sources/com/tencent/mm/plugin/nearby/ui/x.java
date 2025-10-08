package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143397d;

    public x(NearbyFriendsUI nearbyFriendsUI) {
        this.f143397d = nearbyFriendsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyFriendsUI nearbyFriendsUI = this.f143397d;
        m0 m0Var = nearbyFriendsUI.f143279z;
        if (m0Var != null) {
            nearbyFriendsUI.f143266m = new sb3.g(1, m0Var.f143352b, m0Var.f143351a, m0Var.f143353c, 0, "", "");
            nearbyFriendsUI.f143261e = tw4.e1.P(nearbyFriendsUI.getContext(), nearbyFriendsUI.getString(R.string.f46545yv), nearbyFriendsUI.getString(R.string.h6l), true, true, new y(nearbyFriendsUI));
            sb3.e.a(3);
            rg0.j1.d().g(nearbyFriendsUI.f143266m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
