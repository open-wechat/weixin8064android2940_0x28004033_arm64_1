package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.d;

/* loaded from: classes8.dex */
public class DrawArcActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<DrawArcActionArg> CREATOR = new d();

    /* renamed from: e */
    public float f72627e;

    /* renamed from: f */
    public float f72628f;

    /* renamed from: g */
    public float f72629g;

    /* renamed from: h */
    public float f72630h;

    /* renamed from: i */
    public float f72631i;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72627e = parcel.readFloat();
        this.f72628f = parcel.readFloat();
        this.f72629g = parcel.readFloat();
        this.f72630h = parcel.readFloat();
        this.f72631i = parcel.readFloat();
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
        if (!(obj instanceof DrawArcActionArg) || !super.equals(obj)) {
            return false;
        }
        DrawArcActionArg drawArcActionArg = (DrawArcActionArg) obj;
        return Float.compare(drawArcActionArg.f72627e, this.f72627e) == 0 && Float.compare(drawArcActionArg.f72628f, this.f72628f) == 0 && Float.compare(drawArcActionArg.f72629g, this.f72629g) == 0 && Float.compare(drawArcActionArg.f72630h, this.f72630h) == 0 && Float.compare(drawArcActionArg.f72631i, this.f72631i) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72627e), Float.valueOf(this.f72628f), Float.valueOf(this.f72629g), Float.valueOf(this.f72630h), Float.valueOf(this.f72631i));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72627e);
        parcel.writeFloat(this.f72628f);
        parcel.writeFloat(this.f72629g);
        parcel.writeFloat(this.f72630h);
        parcel.writeFloat(this.f72631i);
    }
}
