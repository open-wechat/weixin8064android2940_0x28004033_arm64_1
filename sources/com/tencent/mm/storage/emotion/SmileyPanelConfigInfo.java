package com.tencent.mm.storage.emotion;

import android.os.Parcel;
import android.os.Parcelable;
import gl.da;
import ht4.e0;
import uu4.c0;

/* loaded from: classes4.dex */
public class SmileyPanelConfigInfo extends da implements Parcelable {

    /* renamed from: p, reason: collision with root package name */
    public static final e0 f183375p = da.initAutoDBInfo(SmileyPanelConfigInfo.class);
    public static final Parcelable.Creator<SmileyPanelConfigInfo> CREATOR = new c0();

    public SmileyPanelConfigInfo(Parcel parcel) {
        this.field_position = parcel.readInt();
        this.field_key = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.da, ht4.f0
    public e0 getDBInfo() {
        return null;
    }

    public String toString() {
        return "index:" + this.field_position + "key  :" + this.field_key;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.field_position);
        parcel.writeString(this.field_key);
    }

    public SmileyPanelConfigInfo() {
    }

    public SmileyPanelConfigInfo(int i16, String str) {
        this.field_position = i16;
        this.field_key = str;
    }
}
