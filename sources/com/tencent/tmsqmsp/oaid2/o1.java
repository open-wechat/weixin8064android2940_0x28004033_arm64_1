package com.tencent.tmsqmsp.oaid2;

import android.content.pm.PackageManager;

/* loaded from: classes8.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f202239d;

    public o1(m mVar) {
        this.f202239d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        this.f202239d.c();
    }
}
