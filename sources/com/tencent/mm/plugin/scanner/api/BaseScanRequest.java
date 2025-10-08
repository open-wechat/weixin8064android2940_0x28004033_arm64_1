package com.tencent.mm.plugin.scanner.api;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import xm3.a;

/* loaded from: classes4.dex */
public class BaseScanRequest implements Parcelable {
    public static final Parcelable.Creator<BaseScanRequest> CREATOR = new a();

    /* renamed from: d */
    public boolean f149323d;

    /* renamed from: e */
    public boolean f149324e;

    /* renamed from: f */
    public boolean f149325f;

    /* renamed from: g */
    public boolean f149326g;

    /* renamed from: h */
    public boolean f149327h;

    /* renamed from: i */
    public Bundle f149328i;

    public BaseScanRequest() {
        this.f149323d = false;
        this.f149324e = false;
        this.f149325f = false;
        this.f149326g = true;
        this.f149327h = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("BaseScanRequest{hideBottomTab: %b, hideScanTips: %b, hideFlashSwitcher: %b, hideGalleryButton: %b, hideOptionMenu: %b}", Boolean.valueOf(this.f149323d), Boolean.valueOf(this.f149324e), Boolean.valueOf(this.f149325f), Boolean.valueOf(this.f149326g), Boolean.valueOf(this.f149327h));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f149323d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f149324e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f149325f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f149326g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f149327h ? (byte) 1 : (byte) 0);
        parcel.writeBundle(this.f149328i);
    }

    public BaseScanRequest(Parcel parcel) {
        this.f149323d = false;
        this.f149324e = false;
        this.f149325f = false;
        this.f149326g = true;
        this.f149327h = true;
        this.f149323d = parcel.readByte() != 0;
        this.f149324e = parcel.readByte() != 0;
        this.f149325f = parcel.readByte() != 0;
        this.f149326g = parcel.readByte() != 0;
        this.f149327h = parcel.readByte() != 0;
        this.f149328i = parcel.readBundle();
    }
}
