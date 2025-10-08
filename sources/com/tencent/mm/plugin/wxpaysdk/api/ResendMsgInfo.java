package com.tencent.mm.plugin.wxpaysdk.api;

import android.os.Parcel;
import android.os.Parcelable;
import vm4.m;

/* loaded from: classes.dex */
public class ResendMsgInfo implements Parcelable {
    public static final Parcelable.Creator<ResendMsgInfo> CREATOR = new m();

    /* renamed from: d */
    public String f178374d;

    /* renamed from: e */
    public String f178375e;

    /* renamed from: f */
    public String f178376f;

    /* renamed from: g */
    public String f178377g;

    /* renamed from: h */
    public String f178378h;

    public ResendMsgInfo(Parcel parcel) {
        this.f178374d = parcel.readString();
        this.f178375e = parcel.readString();
        this.f178376f = parcel.readString();
        this.f178377g = parcel.readString();
        this.f178378h = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ResendMsgInfo{title='" + this.f178374d + "', pic='" + this.f178375e + "', description='" + this.f178376f + "', left_button_wording='" + this.f178377g + "', right_button_wording='" + this.f178378h + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178374d);
        parcel.writeString(this.f178375e);
        parcel.writeString(this.f178376f);
        parcel.writeString(this.f178377g);
        parcel.writeString(this.f178378h);
    }
}
