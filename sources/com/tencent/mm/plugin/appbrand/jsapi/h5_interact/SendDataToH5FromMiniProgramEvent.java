package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class SendDataToH5FromMiniProgramEvent extends IEvent implements Parcelable {
    public static final Parcelable.Creator<SendDataToH5FromMiniProgramEvent> CREATOR = new f();

    /* renamed from: g, reason: collision with root package name */
    public String f76491g;

    /* renamed from: h, reason: collision with root package name */
    public String f76492h;

    /* renamed from: i, reason: collision with root package name */
    public int f76493i;

    public SendDataToH5FromMiniProgramEvent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76491g);
        parcel.writeString(this.f76492h);
        parcel.writeInt(this.f76493i);
    }

    public SendDataToH5FromMiniProgramEvent(Parcel parcel) {
        this.f76491g = parcel.readString();
        this.f76492h = parcel.readString();
        this.f76493i = parcel.readInt();
    }
}
