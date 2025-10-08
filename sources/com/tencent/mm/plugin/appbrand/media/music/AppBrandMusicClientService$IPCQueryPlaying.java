package com.tencent.mm.plugin.appbrand.media.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
class AppBrandMusicClientService$IPCQueryPlaying extends MainProcessTask {
    public static final Parcelable.Creator<AppBrandMusicClientService$IPCQueryPlaying> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    public String f80818f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f80819g = false;

    public AppBrandMusicClientService$IPCQueryPlaying() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f80818f = parcel.readString();
        this.f80819g = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        this.f80819g = f.f80824a.c(this.f80818f);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f80818f);
        parcel.writeByte(this.f80819g ? (byte) 1 : (byte) 0);
    }

    public AppBrandMusicClientService$IPCQueryPlaying(Parcel parcel) {
        q(parcel);
    }
}
