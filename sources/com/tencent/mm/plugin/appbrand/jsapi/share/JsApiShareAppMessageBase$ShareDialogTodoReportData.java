package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
class JsApiShareAppMessageBase$ShareDialogTodoReportData implements Parcelable {
    public static final Parcelable.Creator<JsApiShareAppMessageBase$ShareDialogTodoReportData> CREATOR = new s();

    /* renamed from: d */
    public final String f78150d;

    /* renamed from: e */
    public final String f78151e;

    /* renamed from: f */
    public final String f78152f;

    /* renamed from: g */
    public final int f78153g;

    /* renamed from: h */
    public final int f78154h;

    /* renamed from: i */
    public final int f78155i;

    public JsApiShareAppMessageBase$ShareDialogTodoReportData(String str, String str2, String str3, int i16, int i17, int i18) {
        this.f78150d = str;
        this.f78151e = str2;
        this.f78152f = str3;
        this.f78153g = i16;
        this.f78154h = i17;
        this.f78155i = i18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78150d);
        parcel.writeString(this.f78151e);
        parcel.writeString(this.f78152f);
        parcel.writeInt(this.f78153g);
        parcel.writeInt(this.f78154h);
        parcel.writeInt(this.f78155i);
    }

    public JsApiShareAppMessageBase$ShareDialogTodoReportData(Parcel parcel) {
        this.f78150d = parcel.readString();
        this.f78151e = parcel.readString();
        this.f78152f = parcel.readString();
        this.f78153g = parcel.readInt();
        this.f78154h = parcel.readInt();
        this.f78155i = parcel.readInt();
    }
}
