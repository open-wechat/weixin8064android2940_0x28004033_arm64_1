package com.tencent.mm.plugin.appbrand.complaint;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f72754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f72755e;

    public a(Bitmap bitmap, String str) {
        this.f72754d = bitmap;
        this.f72755e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        c.f72758a.a(this.f72754d, this.f72755e);
    }
}
