package com.tencent.mm.ipcinvoker.extension;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class XIPCInvoker$WrapperParcelable implements Parcelable {
    public static final Parcelable.Creator<XIPCInvoker$WrapperParcelable> CREATOR = new k();

    /* renamed from: d, reason: collision with root package name */
    public String f64343d;

    /* renamed from: e, reason: collision with root package name */
    public Object f64344e;

    public XIPCInvoker$WrapperParcelable(f fVar) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        a aVarB;
        parcel.writeString(this.f64343d);
        Object obj = this.f64344e;
        if (obj == null || (aVarB = c.b(obj)) == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeString(aVarB.getName());
        aVarB.c(this.f64344e, parcel);
    }

    public XIPCInvoker$WrapperParcelable(String str, Object obj) {
        this.f64343d = str;
        this.f64344e = obj;
    }
}
