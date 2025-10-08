package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.Arrays;
import r8.b;

/* loaded from: classes11.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new b();

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f25744e;

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f25744e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BinaryFrame.class != obj.getClass()) {
            return false;
        }
        BinaryFrame binaryFrame = (BinaryFrame) obj;
        return this.f25763d.equals(binaryFrame.f25763d) && Arrays.equals(this.f25744e, binaryFrame.f25744e);
    }

    public int hashCode() {
        return ((u5.CTRL_INDEX + this.f25763d.hashCode()) * 31) + Arrays.hashCode(this.f25744e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25763d);
        parcel.writeByteArray(this.f25744e);
    }

    public BinaryFrame(Parcel parcel) {
        super(parcel.readString());
        this.f25744e = parcel.createByteArray();
    }
}
