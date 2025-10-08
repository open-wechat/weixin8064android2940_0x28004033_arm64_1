package com.tencent.mm.plugin.appbrand.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class s9 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f84986e;

    public s9(String str, WeakReference weakReference) {
        this.f84985d = str;
        this.f84986e = weakReference;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIMoveTaskToBackGuardIPCHelper", "callback invoke, key:" + this.f84985d, null);
        AppBrandUI appBrandUI = (AppBrandUI) this.f84986e.get();
        if (appBrandUI != null) {
            appBrandUI.e7();
        }
    }
}
