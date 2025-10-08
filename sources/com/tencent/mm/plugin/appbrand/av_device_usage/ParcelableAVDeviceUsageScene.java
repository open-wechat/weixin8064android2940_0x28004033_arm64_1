package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/av_device_usage/ParcelableAVDeviceUsageScene;", "", "Landroid/os/Parcelable;", "com/tencent/mm/plugin/appbrand/av_device_usage/j0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ParcelableAVDeviceUsageScene implements Parcelable {
    public static final Parcelable.Creator<ParcelableAVDeviceUsageScene> CREATOR;

    /* renamed from: e, reason: collision with root package name */
    public static final j0 f72272e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ParcelableAVDeviceUsageScene[] f72273f;

    /* renamed from: d, reason: collision with root package name */
    public final b41.d f72274d;

    static {
        ParcelableAVDeviceUsageScene[] parcelableAVDeviceUsageSceneArr = {new ParcelableAVDeviceUsageScene("Phone", 0, b41.d.f11847d), new ParcelableAVDeviceUsageScene("VOIP", 1, b41.d.f11848e), new ParcelableAVDeviceUsageScene("LivePusher", 2, b41.d.f11849f), new ParcelableAVDeviceUsageScene("AppBrandVOIP", 3, b41.d.f11850g), new ParcelableAVDeviceUsageScene("AppBrandLivePusher", 4, b41.d.f11851h), new ParcelableAVDeviceUsageScene("AppBrandLivePlayer", 5, b41.d.f11852i)};
        f72273f = parcelableAVDeviceUsageSceneArr;
        wh5.b.a(parcelableAVDeviceUsageSceneArr);
        f72272e = new j0(null);
        CREATOR = new k0();
    }

    public ParcelableAVDeviceUsageScene(String str, int i16, b41.d dVar) {
        this.f72274d = dVar;
    }

    public static ParcelableAVDeviceUsageScene valueOf(String str) {
        return (ParcelableAVDeviceUsageScene) Enum.valueOf(ParcelableAVDeviceUsageScene.class, str);
    }

    public static ParcelableAVDeviceUsageScene[] values() {
        return (ParcelableAVDeviceUsageScene[]) f72273f.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(name());
    }
}
