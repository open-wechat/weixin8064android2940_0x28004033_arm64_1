package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.pv3;

/* loaded from: classes9.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ pv3 f143369d;

    /* renamed from: e */
    public final /* synthetic */ q0 f143370e;

    public p0(q0 q0Var, pv3 pv3Var) {
        this.f143370e = q0Var;
        this.f143369d = pv3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$NearbyFriendAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f143370e;
        l0 l0Var = (l0) ((HashMap) q0Var.f143375g.f143268o).get(this.f143369d.f407688d);
        if (l0Var != null) {
            l0Var.f143345j++;
            l0Var.f143348m = true;
            l0Var.f143347l |= 2;
        }
        q0Var.f143375g.M6();
        q0Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$NearbyFriendAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
