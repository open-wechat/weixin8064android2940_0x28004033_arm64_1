package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import r8.f;

/* loaded from: classes11.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new f();

    /* renamed from: e, reason: collision with root package name */
    public final String f25759e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25760f;

    /* renamed from: g, reason: collision with root package name */
    public final String f25761g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f25762h;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f25759e = str;
        this.f25760f = str2;
        this.f25761g = str3;
        this.f25762h = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return d0.a(this.f25759e, geobFrame.f25759e) && d0.a(this.f25760f, geobFrame.f25760f) && d0.a(this.f25761g, geobFrame.f25761g) && Arrays.equals(this.f25762h, geobFrame.f25762h);
    }

    public int hashCode() {
        String str = this.f25759e;
        int iHashCode = (u5.CTRL_INDEX + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25760f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25761g;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25762h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25759e);
        parcel.writeString(this.f25760f);
        parcel.writeString(this.f25761g);
        parcel.writeByteArray(this.f25762h);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f25759e = parcel.readString();
        this.f25760f = parcel.readString();
        this.f25761g = parcel.readString();
        this.f25762h = parcel.createByteArray();
    }
}
