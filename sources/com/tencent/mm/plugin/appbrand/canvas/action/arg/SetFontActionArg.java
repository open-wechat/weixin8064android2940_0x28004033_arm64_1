package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.v;

/* loaded from: classes8.dex */
public class SetFontActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetFontActionArg> CREATOR = new v();

    /* renamed from: e */
    public String f72685e;

    /* renamed from: f */
    public float f72686f;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72685e = parcel.readString();
        this.f72686f = parcel.readFloat();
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
        if (!(obj instanceof SetFontActionArg) || !super.equals(obj)) {
            return false;
        }
        SetFontActionArg setFontActionArg = (SetFontActionArg) obj;
        return Float.compare(setFontActionArg.f72686f, this.f72686f) == 0 && Objects.equals(this.f72685e, setFontActionArg.f72685e);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f72685e, Float.valueOf(this.f72686f));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeString(this.f72685e);
        parcel.writeFloat(this.f72686f);
    }
}
