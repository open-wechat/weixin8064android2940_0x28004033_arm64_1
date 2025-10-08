package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class i6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f177113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f177114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f177115f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f177116g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f177117h;

    public i6(gj4.m mVar, String str, String str2, Bundle bundle, boolean z16) {
        this.f177113d = mVar;
        this.f177114e = str;
        this.f177115f = str2;
        this.f177116g = bundle;
        this.f177117h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            gj4.m mVar = this.f177113d;
            if (mVar != null) {
                mVar.M(this.f177114e, this.f177115f, gj4.a.a(this.f177116g), this.f177117h);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadWebViewStubCallback", "In jsapi onHandleEnd method, it happens something unwanted!", null);
        }
    }
}
