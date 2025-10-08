package com.tencent.mm.plugin.webview.modeltools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
final class WebViewClipBoardHelper$ClipBoardDataWrapper implements Parcelable {
    public static final Parcelable.Creator<WebViewClipBoardHelper$ClipBoardDataWrapper> CREATOR = new d0();

    /* renamed from: d */
    public String f173181d;

    /* renamed from: e */
    public int f173182e;

    /* renamed from: f */
    public int f173183f;

    /* renamed from: g */
    public String f173184g;

    public WebViewClipBoardHelper$ClipBoardDataWrapper(Parcel parcel) {
        this.f173181d = parcel.readString();
        this.f173182e = parcel.readInt();
        this.f173183f = parcel.readInt();
        this.f173184g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f173181d);
        parcel.writeInt(this.f173182e);
        parcel.writeInt(this.f173183f);
        parcel.writeString(this.f173184g);
    }
}
