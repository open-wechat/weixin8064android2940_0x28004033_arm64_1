package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;

/* loaded from: classes8.dex */
public final class r8 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcel f70907d;

    public r8(Parcel parcel) {
        this.f70907d = parcel;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        this.f70907d.recycle();
    }
}
