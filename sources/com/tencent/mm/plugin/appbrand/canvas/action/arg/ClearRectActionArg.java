package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.a;

/* loaded from: classes8.dex */
public class ClearRectActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<ClearRectActionArg> CREATOR = new a();

    /* renamed from: e */
    public float f72620e;

    /* renamed from: f */
    public float f72621f;

    /* renamed from: g */
    public float f72622g;

    /* renamed from: h */
    public float f72623h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72620e = parcel.readFloat();
        this.f72621f = parcel.readFloat();
        this.f72622g = parcel.readFloat();
        this.f72623h = parcel.readFloat();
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
        if (!(obj instanceof ClearRectActionArg) || !super.equals(obj)) {
            return false;
        }
        ClearRectActionArg clearRectActionArg = (ClearRectActionArg) obj;
        return Float.compare(clearRectActionArg.f72620e, this.f72620e) == 0 && Float.compare(clearRectActionArg.f72621f, this.f72621f) == 0 && Float.compare(clearRectActionArg.f72622g, this.f72622g) == 0 && Float.compare(clearRectActionArg.f72623h, this.f72623h) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72620e), Float.valueOf(this.f72621f), Float.valueOf(this.f72622g), Float.valueOf(this.f72623h));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72620e);
        parcel.writeFloat(this.f72621f);
        parcel.writeFloat(this.f72622g);
        parcel.writeFloat(this.f72623h);
    }
}
