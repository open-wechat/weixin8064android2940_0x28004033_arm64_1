package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143305d;

    public d0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143305d = nearbyFriendsUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        NearbyFriendsUI nearbyFriendsUI = this.f143305d;
        nearbyFriendsUI.C = true;
        com.tencent.mm.plugin.report.service.f0.e(11);
        if (nearbyFriendsUI.f143264h != null) {
            rg0.j1.d().d(nearbyFriendsUI.f143264h);
        }
        m2.j("MicroMsg.NearbyFriend", "[MonsterzDai]  [loading cancel] cancel in loading", null);
        if (nearbyFriendsUI.f143275v) {
            return;
        }
        nearbyFriendsUI.finish();
        m2.j("MicroMsg.NearbyFriend", "[MonsterzDai]  [loading cancel] cancel in first loading", null);
    }
}
