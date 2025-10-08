package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143313d;

    public g0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143313d = nearbyFriendsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyFriendsUI nearbyFriendsUI = this.f143313d;
        nearbyFriendsUI.f143263g.removeHeaderView(nearbyFriendsUI.f143278y);
        nearbyFriendsUI.f143278y = null;
        Intent intent = new Intent(nearbyFriendsUI, (Class<?>) NearbySayHiListUI.class);
        intent.putExtra("k_say_hi_type", 2);
        intent.putExtra("show_clear_header", true);
        nearbyFriendsUI.startActivityForResult(intent, TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
