package com.tencent.mm.plugin.webview.ui.tools;

import android.content.pm.PackageManager;

/* loaded from: classes6.dex */
public class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f175579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f175580e;

    public l6(a6 a6Var, boolean z16) {
        this.f175580e = a6Var;
        this.f175579d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws PackageManager.NameNotFoundException {
        this.f175580e.D(this.f175579d);
    }
}
