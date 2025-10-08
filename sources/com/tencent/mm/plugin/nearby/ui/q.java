package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyFriendsIntroUI f143371d;

    public q(NearbyFriendsIntroUI nearbyFriendsIntroUI) {
        this.f143371d = nearbyFriendsIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyFriendsIntroUI nearbyFriendsIntroUI = this.f143371d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = nearbyFriendsIntroUI.f143259e;
        if (g0Var == null) {
            nearbyFriendsIntroUI.f143259e = tw4.e1.w(nearbyFriendsIntroUI.getContext(), nearbyFriendsIntroUI.getString(R.string.yv), null, nearbyFriendsIntroUI.f143260f, new p(this), null);
        } else {
            g0Var.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
