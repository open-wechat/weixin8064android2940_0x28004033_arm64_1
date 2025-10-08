package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.h;

/* loaded from: classes8.dex */
public class FillRectActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<FillRectActionArg> CREATOR = new h();

    /* renamed from: e */
    public float f72650e;

    /* renamed from: f */
    public float f72651f;

    /* renamed from: g */
    public float f72652g;

    /* renamed from: h */
    public float f72653h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72650e = parcel.readFloat();
        this.f72651f = parcel.readFloat();
        this.f72652g = parcel.readFloat();
        this.f72653h = parcel.readFloat();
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
        if (!(obj instanceof FillRectActionArg) || !super.equals(obj)) {
            return false;
        }
        FillRectActionArg fillRectActionArg = (FillRectActionArg) obj;
        return Float.compare(fillRectActionArg.f72650e, this.f72650e) == 0 && Float.compare(fillRectActionArg.f72651f, this.f72651f) == 0 && Float.compare(fillRectActionArg.f72652g, this.f72652g) == 0 && Float.compare(fillRectActionArg.f72653h, this.f72653h) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72650e), Float.valueOf(this.f72651f), Float.valueOf(this.f72652g), Float.valueOf(this.f72653h));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72650e);
        parcel.writeFloat(this.f72651f);
        parcel.writeFloat(this.f72652g);
        parcel.writeFloat(this.f72653h);
    }
}
