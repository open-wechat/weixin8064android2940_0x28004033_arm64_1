package com.tencent.mm.ui;

import com.tencent.mm.ui.AppBrandNotifySettingsUI;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI.AnonymousClass1 f197697d;

    public u0(AppBrandNotifySettingsUI.AnonymousClass1 anonymousClass1) {
        this.f197697d = anonymousClass1;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandNotifySettingsUI.this.f184985f.notifyDataSetChanged();
    }
}
