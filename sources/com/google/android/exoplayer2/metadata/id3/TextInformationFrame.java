package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import r8.k;

/* loaded from: classes11.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new k();

    /* renamed from: e, reason: collision with root package name */
    public final String f25766e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25767f;

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f25766e = str2;
        this.f25767f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.f25763d.equals(textInformationFrame.f25763d) && d0.a(this.f25766e, textInformationFrame.f25766e) && d0.a(this.f25767f, textInformationFrame.f25767f);
    }

    public int hashCode() {
        int iHashCode = (u5.CTRL_INDEX + this.f25763d.hashCode()) * 31;
        String str = this.f25766e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25767f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25763d);
        parcel.writeString(this.f25766e);
        parcel.writeString(this.f25767f);
    }

    public TextInformationFrame(Parcel parcel) {
        super(parcel.readString());
        this.f25766e = parcel.readString();
        this.f25767f = parcel.readString();
    }
}
