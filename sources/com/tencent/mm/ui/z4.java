package com.tencent.mm.ui;

import android.content.Intent;

/* loaded from: classes9.dex */
public class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f199306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f199307e;

    public z4(FindMoreFriendsUI findMoreFriendsUI, Intent intent) {
        this.f199307e = findMoreFriendsUI;
        this.f199306d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f199307e.getContext(), "webview", ".ui.tools.WebViewUI", this.f199306d, null);
    }
}
