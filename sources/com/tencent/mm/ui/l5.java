package com.tencent.mm.ui;

import android.content.res.Resources;

/* loaded from: classes9.dex */
public class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195913d;

    public l5(FindMoreFriendsUI findMoreFriendsUI) {
        this.f195913d = findMoreFriendsUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        FindMoreFriendsUI findMoreFriendsUI = this.f195913d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "status %d (%d), extStatus %d (%d), pluginFlag %d (%d)", Integer.valueOf(findMoreFriendsUI.N), Integer.valueOf(nt0.w1.q()), Long.valueOf(findMoreFriendsUI.P), Long.valueOf(nt0.w1.k()), Integer.valueOf(findMoreFriendsUI.Q), Integer.valueOf(nt0.w1.o()));
        findMoreFriendsUI.P = nt0.w1.k();
        findMoreFriendsUI.N = nt0.w1.q();
        findMoreFriendsUI.Q = nt0.w1.o();
        findMoreFriendsUI.R = nt0.w1.i();
        findMoreFriendsUI.i1();
    }
}
