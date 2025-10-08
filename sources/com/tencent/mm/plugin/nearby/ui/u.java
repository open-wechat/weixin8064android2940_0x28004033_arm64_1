package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.rtmp.TXLiveConstants;
import tw4.t4;

/* loaded from: classes9.dex */
public class u implements t4 {

    /* renamed from: d */
    public final /* synthetic */ w f143393d;

    public u(w wVar) {
        this.f143393d = wVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        w wVar = this.f143393d;
        if (i16 == 0) {
            NearbyFriendsUI nearbyFriendsUI = wVar.f143395d;
            nearbyFriendsUI.f143270q = 4;
            nearbyFriendsUI.f143269p = false;
            rg0.j1.u().d().w(16386, Integer.valueOf(wVar.f143395d.f143270q));
            wVar.f143395d.L6();
            return;
        }
        if (i16 == 1) {
            NearbyFriendsUI nearbyFriendsUI2 = wVar.f143395d;
            nearbyFriendsUI2.f143270q = 3;
            nearbyFriendsUI2.f143269p = false;
            rg0.j1.u().d().w(16386, Integer.valueOf(wVar.f143395d.f143270q));
            wVar.f143395d.L6();
            return;
        }
        if (i16 == 2) {
            NearbyFriendsUI nearbyFriendsUI3 = wVar.f143395d;
            nearbyFriendsUI3.f143270q = 1;
            nearbyFriendsUI3.f143269p = false;
            rg0.j1.u().d().w(16386, Integer.valueOf(wVar.f143395d.f143270q));
            wVar.f143395d.L6();
            return;
        }
        if (i16 == 3) {
            Intent intent = new Intent(wVar.f143395d, (Class<?>) NearbySayHiListUI.class);
            intent.putExtra("k_say_hi_type", 2);
            wVar.f143395d.startActivityForResult(intent, TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
        } else {
            if (i16 != 4) {
                return;
            }
            wVar.f143395d.f143265i = new sb3.f(2, 0.0f, 0.0f, 0, 0, "", "");
            rg0.j1.d().g(wVar.f143395d.f143265i);
            NearbyFriendsUI nearbyFriendsUI4 = wVar.f143395d;
            nearbyFriendsUI4.f143261e = tw4.e1.P(nearbyFriendsUI4.getContext(), wVar.f143395d.getString(R.string.yv), wVar.f143395d.getString(R.string.h5z), true, true, new t(this));
        }
    }
}
