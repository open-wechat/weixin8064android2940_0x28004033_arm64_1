package com.tencent.mm.plugin.appbrand.page.web_renderingcache;

import android.os.Parcel;
import android.os.Parcelable;
import hb1.h;

/* loaded from: classes8.dex */
public class WebRenderingCacheDirectoryDescriptor implements Parcelable {
    public static final Parcelable.Creator<WebRenderingCacheDirectoryDescriptor> CREATOR = new h();

    /* renamed from: d */
    public String f82122d;

    public WebRenderingCacheDirectoryDescriptor(Parcel parcel) {
        this.f82122d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f82122d);
    }
}
