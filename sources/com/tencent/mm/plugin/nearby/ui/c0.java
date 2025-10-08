package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143302a;

    public c0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143302a = nearbyFriendsUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        NearbyFriendsUI nearbyFriendsUI = this.f143302a;
        if (zBooleanValue) {
            int i16 = NearbyFriendsUI.E;
            nearbyFriendsUI.L6();
            return;
        }
        View viewFindViewById = nearbyFriendsUI.findViewById(R.id.k5p);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$2", "onOp", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$2", "onOp", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        nearbyFriendsUI.f143263g.setVisibility(8);
    }
}
