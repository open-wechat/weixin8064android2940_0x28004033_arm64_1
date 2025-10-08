package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68444d;

    public f2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68444d = launchAAByPersonAmountSelectUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = LaunchAAByPersonAmountSelectUI.D;
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68444d;
        launchAAByPersonAmountSelectUI.d7();
        launchAAByPersonAmountSelectUI.c7();
    }
}
