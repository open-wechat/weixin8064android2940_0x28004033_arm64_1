package com.tencent.mm.plugin.honey_pay.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import dy2.a;
import java.io.IOException;
import wq4.gl3;

/* loaded from: classes4.dex */
public class HoneyPayCardType implements Parcelable {
    public static final Parcelable.Creator<HoneyPayCardType> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f133793d;

    public HoneyPayCardType(gl3 gl3Var) {
        try {
            this.f133793d = gl3Var.toByteArray();
        } catch (IOException e16) {
            m2.n("MicroMsg.HoneyPayCardType", e16, "", new Object[0]);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] bArr = this.f133793d;
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
    }

    public HoneyPayCardType(Parcel parcel) {
        byte[] bArr = new byte[parcel.readInt()];
        this.f133793d = bArr;
        parcel.readByteArray(bArr);
    }
}
