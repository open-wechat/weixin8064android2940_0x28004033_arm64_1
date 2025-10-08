package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import q8.a;

/* loaded from: classes11.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final String f25734d;

    /* renamed from: e, reason: collision with root package name */
    public final String f25735e;

    /* renamed from: f, reason: collision with root package name */
    public final long f25736f;

    /* renamed from: g, reason: collision with root package name */
    public final long f25737g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f25738h;

    /* renamed from: i, reason: collision with root package name */
    public int f25739i;

    public EventMessage(String str, String str2, long j16, long j17, byte[] bArr) {
        this.f25734d = str;
        this.f25735e = str2;
        this.f25736f = j16;
        this.f25737g = j17;
        this.f25738h = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f25736f == eventMessage.f25736f && this.f25737g == eventMessage.f25737g && d0.a(this.f25734d, eventMessage.f25734d) && d0.a(this.f25735e, eventMessage.f25735e) && Arrays.equals(this.f25738h, eventMessage.f25738h);
    }

    public int hashCode() {
        if (this.f25739i == 0) {
            String str = this.f25734d;
            int iHashCode = (u5.CTRL_INDEX + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f25735e;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j16 = this.f25736f;
            int i16 = (iHashCode2 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
            long j17 = this.f25737g;
            this.f25739i = ((i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31) + Arrays.hashCode(this.f25738h);
        }
        return this.f25739i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25734d);
        parcel.writeString(this.f25735e);
        parcel.writeLong(this.f25736f);
        parcel.writeLong(this.f25737g);
        parcel.writeByteArray(this.f25738h);
    }

    public EventMessage(Parcel parcel) {
        this.f25734d = parcel.readString();
        this.f25735e = parcel.readString();
        this.f25736f = parcel.readLong();
        this.f25737g = parcel.readLong();
        this.f25738h = parcel.createByteArray();
    }
}
