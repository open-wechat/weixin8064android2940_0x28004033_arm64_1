package com.tencent.mm.sdk.platformtools;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AccessibilityManager f181945d;

    public a(AccessibilityManager accessibilityManager) {
        this.f181945d = accessibilityManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f181945d);
    }
}
