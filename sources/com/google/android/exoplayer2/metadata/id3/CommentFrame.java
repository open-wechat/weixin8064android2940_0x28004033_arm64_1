package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import r8.e;

/* loaded from: classes11.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new e();

    /* renamed from: e, reason: collision with root package name */
    public final String f25756e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25757f;

    /* renamed from: g, reason: collision with root package name */
    public final String f25758g;

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f25756e = str;
        this.f25757f = str2;
        this.f25758g = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return d0.a(this.f25757f, commentFrame.f25757f) && d0.a(this.f25756e, commentFrame.f25756e) && d0.a(this.f25758g, commentFrame.f25758g);
    }

    public int hashCode() {
        String str = this.f25756e;
        int iHashCode = (u5.CTRL_INDEX + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25757f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25758g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25763d);
        parcel.writeString(this.f25756e);
        parcel.writeString(this.f25758g);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        this.f25756e = parcel.readString();
        this.f25757f = parcel.readString();
        this.f25758g = parcel.readString();
    }
}
