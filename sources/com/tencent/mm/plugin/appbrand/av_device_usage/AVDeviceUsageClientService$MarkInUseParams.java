package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/av_device_usage/AVDeviceUsageClientService$MarkInUseParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class AVDeviceUsageClientService$MarkInUseParams implements Parcelable {
    public static final Parcelable.Creator<AVDeviceUsageClientService$MarkInUseParams> CREATOR = new a();

    /* renamed from: d */
    public final ParcelableAVDeviceUsageScene f72263d;

    /* renamed from: e */
    public final boolean f72264e;

    /* renamed from: f */
    public final String f72265f;

    public AVDeviceUsageClientService$MarkInUseParams(ParcelableAVDeviceUsageScene parcelableScene, boolean z16, String token) {
        kotlin.jvm.internal.o.g(parcelableScene, "parcelableScene");
        kotlin.jvm.internal.o.g(token, "token");
        this.f72263d = parcelableScene;
        this.f72264e = z16;
        this.f72265f = token;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        this.f72263d.writeToParcel(out, i16);
        out.writeInt(this.f72264e ? 1 : 0);
        out.writeString(this.f72265f);
    }
}
