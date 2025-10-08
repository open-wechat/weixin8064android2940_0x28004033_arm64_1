package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.g;

/* loaded from: classes8.dex */
public class DrawTextActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<DrawTextActionArg> CREATOR = new g();

    /* renamed from: e */
    public String f72646e;

    /* renamed from: f */
    public float f72647f;

    /* renamed from: g */
    public float f72648g;

    /* renamed from: h */
    public float f72649h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72646e = parcel.readString();
        this.f72647f = parcel.readFloat();
        this.f72648g = parcel.readFloat();
        this.f72649h = parcel.readFloat();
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
        if (!(obj instanceof DrawTextActionArg) || !super.equals(obj)) {
            return false;
        }
        DrawTextActionArg drawTextActionArg = (DrawTextActionArg) obj;
        return Float.compare(drawTextActionArg.f72647f, this.f72647f) == 0 && Float.compare(drawTextActionArg.f72648g, this.f72648g) == 0 && Float.compare(drawTextActionArg.f72649h, this.f72649h) == 0 && Objects.equals(this.f72646e, drawTextActionArg.f72646e);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f72646e, Float.valueOf(this.f72647f), Float.valueOf(this.f72648g), Float.valueOf(this.f72649h));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeString(this.f72646e);
        parcel.writeFloat(this.f72647f);
        parcel.writeFloat(this.f72648g);
        parcel.writeFloat(this.f72649h);
    }
}
