package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class a5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f185527d;

    public a5(FindMoreFriendsUI findMoreFriendsUI, Runnable runnable) {
        this.f185527d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f185527d.run();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_JD_ENTRANCE_DECLARE_CLICK_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
