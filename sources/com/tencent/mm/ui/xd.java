package com.tencent.mm.ui;

import com.tencent.mm.ui.MainTabUI;

/* loaded from: classes9.dex */
public class xd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f199190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainTabUI.TabsAdapter f199191e;

    public xd(MainTabUI.TabsAdapter tabsAdapter, int i16) {
        this.f199191e = tabsAdapter;
        this.f199190d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainTabUI.TabsAdapter tabsAdapter = this.f199191e;
        MainTabUI mainTabUI = MainTabUI.this;
        mainTabUI.b(mainTabUI.f185353f, mainTabUI.f185352e);
        MainTabUI.this.c(this.f199190d);
    }
}
