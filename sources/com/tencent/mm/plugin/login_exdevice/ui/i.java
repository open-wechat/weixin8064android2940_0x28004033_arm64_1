package com.tencent.mm.plugin.login_exdevice.ui;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f136332e;

    public i(j jVar, Bitmap bitmap) {
        this.f136332e = jVar;
        this.f136331d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f136332e.f136334e.f136311n.setImageBitmap(this.f136331d);
    }
}
