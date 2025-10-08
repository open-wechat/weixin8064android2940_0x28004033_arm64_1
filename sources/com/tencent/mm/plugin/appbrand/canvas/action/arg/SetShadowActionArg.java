package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.h0;

/* loaded from: classes8.dex */
public class SetShadowActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetShadowActionArg> CREATOR = new h0();

    /* renamed from: e */
    public float f72703e;

    /* renamed from: f */
    public float f72704f;

    /* renamed from: g */
    public float f72705g;

    /* renamed from: h */
    public int f72706h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72703e = parcel.readFloat();
        this.f72704f = parcel.readFloat();
        this.f72705g = parcel.readFloat();
        this.f72706h = parcel.readInt();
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
        if (!(obj instanceof SetShadowActionArg) || !super.equals(obj)) {
            return false;
        }
        SetShadowActionArg setShadowActionArg = (SetShadowActionArg) obj;
        return Float.compare(setShadowActionArg.f72703e, this.f72703e) == 0 && Float.compare(setShadowActionArg.f72704f, this.f72704f) == 0 && Float.compare(setShadowActionArg.f72705g, this.f72705g) == 0 && this.f72706h == setShadowActionArg.f72706h;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72703e), Float.valueOf(this.f72704f), Float.valueOf(this.f72705g), Integer.valueOf(this.f72706h));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72703e);
        parcel.writeFloat(this.f72704f);
        parcel.writeFloat(this.f72705g);
        parcel.writeInt(this.f72706h);
    }
}
