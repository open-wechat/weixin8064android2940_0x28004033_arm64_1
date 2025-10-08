package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyFriendShowSayHiUI f143358d;

    public n(NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI) {
        this.f143358d = nearbyFriendShowSayHiUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(14L);
        NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI = this.f143358d;
        Intent intent = new Intent(this.f143358d, (Class<?>) NearbyFriendsUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(nearbyFriendShowSayHiUI, arrayList2.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        nearbyFriendShowSayHiUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(nearbyFriendShowSayHiUI, "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
