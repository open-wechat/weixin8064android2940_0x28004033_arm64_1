package com.tencent.mm.plugin.appbrand.floatball;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
final class AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult> CREATOR = new q();

    /* renamed from: d */
    public boolean f73634d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f73634d = parcel.readByte() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f73634d ? (byte) 1 : (byte) 0);
    }
}
