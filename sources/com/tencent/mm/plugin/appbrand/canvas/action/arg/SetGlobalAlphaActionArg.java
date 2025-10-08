package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.a0;

/* loaded from: classes8.dex */
public class SetGlobalAlphaActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetGlobalAlphaActionArg> CREATOR = new a0();

    /* renamed from: e */
    public int f72691e;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72691e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetGlobalAlphaActionArg) && super.equals(obj) && this.f72691e == ((SetGlobalAlphaActionArg) obj).f72691e;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f72691e));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeInt(this.f72691e);
    }
}
