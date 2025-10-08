package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.s;

/* loaded from: classes8.dex */
public class ScaleActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<ScaleActionArg> CREATOR = new s();

    /* renamed from: e */
    public float f72681e;

    /* renamed from: f */
    public float f72682f;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72681e = parcel.readFloat();
        this.f72682f = parcel.readFloat();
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
        if (!(obj instanceof ScaleActionArg) || !super.equals(obj)) {
            return false;
        }
        ScaleActionArg scaleActionArg = (ScaleActionArg) obj;
        return Float.compare(scaleActionArg.f72681e, this.f72681e) == 0 && Float.compare(scaleActionArg.f72682f, this.f72682f) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72681e), Float.valueOf(this.f72682f));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72681e);
        parcel.writeFloat(this.f72682f);
    }
}
