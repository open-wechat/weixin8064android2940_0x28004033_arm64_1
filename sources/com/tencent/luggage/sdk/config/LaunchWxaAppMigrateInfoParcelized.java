package com.tencent.luggage.sdk.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ud.l;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/config/LaunchWxaAppMigrateInfoParcelized;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LaunchWxaAppMigrateInfoParcelized implements Parcelable {
    public static final Parcelable.Creator<LaunchWxaAppMigrateInfoParcelized> CREATOR = new l();

    /* renamed from: d */
    public final String f28841d;

    public LaunchWxaAppMigrateInfoParcelized(String str) {
        this.f28841d = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f28841d);
    }
}
