package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import r8.a;

/* loaded from: classes11.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* renamed from: e, reason: collision with root package name */
    public final String f25740e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25741f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25742g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f25743h;

    public ApicFrame(String str, String str2, int i16, byte[] bArr) {
        super("APIC");
        this.f25740e = str;
        this.f25741f = str2;
        this.f25742g = i16;
        this.f25743h = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f25742g == apicFrame.f25742g && d0.a(this.f25740e, apicFrame.f25740e) && d0.a(this.f25741f, apicFrame.f25741f) && Arrays.equals(this.f25743h, apicFrame.f25743h);
    }

    public int hashCode() {
        int i16 = (u5.CTRL_INDEX + this.f25742g) * 31;
        String str = this.f25740e;
        int iHashCode = (i16 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25741f;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25743h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25740e);
        parcel.writeString(this.f25741f);
        parcel.writeInt(this.f25742g);
        parcel.writeByteArray(this.f25743h);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        this.f25740e = parcel.readString();
        this.f25741f = parcel.readString();
        this.f25742g = parcel.readInt();
        this.f25743h = parcel.createByteArray();
    }
}
