package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AASelectContactUI f68578d;

    public s1(AASelectContactUI aASelectContactUI) {
        this.f68578d = aASelectContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = AASelectContactUI.W;
        this.f68578d.getContentView().findViewById(R.id.cek).findViewById(R.id.f42422k13).sendAccessibilityEvent(128);
    }
}
