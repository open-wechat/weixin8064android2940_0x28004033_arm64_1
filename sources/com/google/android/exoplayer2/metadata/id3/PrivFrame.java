package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import r8.j;

/* loaded from: classes11.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new j();

    /* renamed from: e, reason: collision with root package name */
    public final String f25764e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f25765f;

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.f25764e = str;
        this.f25765f = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PrivFrame.class != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return d0.a(this.f25764e, privFrame.f25764e) && Arrays.equals(this.f25765f, privFrame.f25765f);
    }

    public int hashCode() {
        String str = this.f25764e;
        return ((u5.CTRL_INDEX + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25765f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25764e);
        parcel.writeByteArray(this.f25765f);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        this.f25764e = parcel.readString();
        this.f25765f = parcel.createByteArray();
    }
}
