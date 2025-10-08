package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143297d;

    public a0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143297d = nearbyFriendsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().w(4104, Boolean.TRUE);
        this.f143297d.finish();
    }
}
