package com.tencent.mm.plugin.appbrand.permission.appidABTest;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import jb1.a;

/* loaded from: classes6.dex */
public class AppRuntimeAppidABTestPermissionBundle implements Parcelable, f0 {
    public static final Parcelable.Creator<AppRuntimeAppidABTestPermissionBundle> CREATOR = new a();

    /* renamed from: d */
    public final byte[] f82299d;

    /* renamed from: e */
    public final byte[] f82300e;

    public AppRuntimeAppidABTestPermissionBundle(byte[] bArr, byte[] bArr2) {
        this.f82299d = bArr;
        this.f82300e = bArr2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByteArray(this.f82299d);
        parcel.writeByteArray(this.f82300e);
    }

    public AppRuntimeAppidABTestPermissionBundle(Parcel parcel) {
        this.f82299d = parcel.createByteArray();
        this.f82300e = parcel.createByteArray();
    }
}
