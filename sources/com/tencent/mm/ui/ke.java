package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class ke implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MainTabUnreadMgr$2 f195878d;

    public ke(MainTabUnreadMgr$2 mainTabUnreadMgr$2) {
        this.f195878d = mainTabUnreadMgr$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainTabUnreadMgr$2 mainTabUnreadMgr$2 = this.f195878d;
        yd ydVar = mainTabUnreadMgr$2.f185368d;
        ydVar.f199282i = true;
        com.tencent.mm.sdk.platformtools.x3.l(ydVar.f199283m);
        com.tencent.mm.sdk.platformtools.x3.h(mainTabUnreadMgr$2.f185368d.f199283m);
    }
}
