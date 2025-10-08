package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class n3 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68536a;

    public n3(LaunchAAUI launchAAUI) {
        this.f68536a = launchAAUI;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(bitmap == null);
        objArr[2] = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onLoadImageEnd() url:%s bitmap==null:%s path:%s", objArr);
        this.f68536a.f68331q1 = str2;
        com.tencent.mm.sdk.platformtools.x3.h(new m3(this, bitmap));
    }
}
