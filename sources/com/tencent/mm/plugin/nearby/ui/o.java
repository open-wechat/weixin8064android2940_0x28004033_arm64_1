package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyFriendShowSayHiUI f143366d;

    public o(NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI) {
        this.f143366d = nearbyFriendShowSayHiUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI = this.f143366d;
        Intent intent = new Intent(nearbyFriendShowSayHiUI, (Class<?>) NearbySayHiListUI.class);
        intent.putExtra("k_say_hi_type", 2);
        intent.putExtra("show_clear_header", true);
        nearbyFriendShowSayHiUI.startActivityForResult(intent, TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
