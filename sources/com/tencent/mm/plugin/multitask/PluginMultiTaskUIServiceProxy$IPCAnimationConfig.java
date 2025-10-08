package com.tencent.mm.plugin.multitask;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/multitask/PluginMultiTaskUIServiceProxy$IPCAnimationConfig", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/multitask/w1", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class PluginMultiTaskUIServiceProxy$IPCAnimationConfig implements Parcelable {
    public static final w1 CREATOR = new w1(null);

    /* renamed from: d */
    public final boolean f141596d;

    /* renamed from: e */
    public final boolean f141597e;

    public PluginMultiTaskUIServiceProxy$IPCAnimationConfig(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f141596d = parcel.readByte() != 0;
        this.f141597e = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeByte(this.f141596d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f141597e ? (byte) 1 : (byte) 0);
    }

    public PluginMultiTaskUIServiceProxy$IPCAnimationConfig(boolean z16, boolean z17) {
        this.f141596d = z16;
        this.f141597e = z17;
    }
}
