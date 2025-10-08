package com.tencent.mm.modelsimple;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class BindWordingContent implements Parcelable {
    public static final Parcelable.Creator<BindWordingContent> CREATOR = new e();

    /* renamed from: d */
    public String f67135d;

    /* renamed from: e */
    public String f67136e;

    /* renamed from: f */
    public Integer f67137f;

    public BindWordingContent(String str, String str2) {
        this.f67135d = "";
        this.f67136e = "";
        this.f67137f = 0;
        this.f67135d = str;
        this.f67136e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeStringArray(new String[]{this.f67135d, this.f67136e});
        parcel.writeInt(this.f67137f.intValue());
    }

    public BindWordingContent(Parcel parcel) {
        this.f67135d = "";
        this.f67136e = "";
        this.f67137f = 0;
        String[] strArr = new String[2];
        parcel.readStringArray(strArr);
        this.f67135d = strArr[0];
        this.f67136e = strArr[1];
        this.f67137f = Integer.valueOf(parcel.readInt());
    }
}
