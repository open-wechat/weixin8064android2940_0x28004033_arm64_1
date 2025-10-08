package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.l0;

/* loaded from: classes12.dex */
public class SetTransformActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetTransformActionArg> CREATOR = new l0();

    /* renamed from: e */
    public float f72710e;

    /* renamed from: f */
    public float f72711f;

    /* renamed from: g */
    public float f72712g;

    /* renamed from: h */
    public float f72713h;

    /* renamed from: i */
    public float f72714i;

    /* renamed from: m */
    public float f72715m;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72710e = parcel.readFloat();
        this.f72711f = parcel.readFloat();
        this.f72712g = parcel.readFloat();
        this.f72713h = parcel.readFloat();
        this.f72714i = parcel.readFloat();
        this.f72715m = parcel.readFloat();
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
        if (!(obj instanceof SetTransformActionArg) || !super.equals(obj)) {
            return false;
        }
        SetTransformActionArg setTransformActionArg = (SetTransformActionArg) obj;
        return Float.compare(setTransformActionArg.f72710e, this.f72710e) == 0 && Float.compare(setTransformActionArg.f72711f, this.f72711f) == 0 && Float.compare(setTransformActionArg.f72712g, this.f72712g) == 0 && Float.compare(setTransformActionArg.f72713h, this.f72713h) == 0 && Float.compare(setTransformActionArg.f72714i, this.f72714i) == 0 && Float.compare(setTransformActionArg.f72715m, this.f72715m) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72710e), Float.valueOf(this.f72711f), Float.valueOf(this.f72712g), Float.valueOf(this.f72713h), Float.valueOf(this.f72714i), Float.valueOf(this.f72715m));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72713h);
        parcel.writeFloat(this.f72711f);
        parcel.writeFloat(this.f72712g);
        parcel.writeFloat(this.f72713h);
        parcel.writeFloat(this.f72714i);
        parcel.writeFloat(this.f72715m);
    }
}
