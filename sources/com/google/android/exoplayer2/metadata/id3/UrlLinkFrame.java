package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import r8.l;

/* loaded from: classes11.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new l();

    /* renamed from: e, reason: collision with root package name */
    public final String f25768e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25769f;

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f25768e = str2;
        this.f25769f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f25763d.equals(urlLinkFrame.f25763d) && d0.a(this.f25768e, urlLinkFrame.f25768e) && d0.a(this.f25769f, urlLinkFrame.f25769f);
    }

    public int hashCode() {
        int iHashCode = (u5.CTRL_INDEX + this.f25763d.hashCode()) * 31;
        String str = this.f25768e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25769f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25763d);
        parcel.writeString(this.f25768e);
        parcel.writeString(this.f25769f);
    }

    public UrlLinkFrame(Parcel parcel) {
        super(parcel.readString());
        this.f25768e = parcel.readString();
        this.f25769f = parcel.readString();
    }
}
