package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.f;

/* loaded from: classes8.dex */
public class DrawRectActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<DrawRectActionArg> CREATOR = new f();

    /* renamed from: e */
    public float f72642e;

    /* renamed from: f */
    public float f72643f;

    /* renamed from: g */
    public float f72644g;

    /* renamed from: h */
    public float f72645h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72642e = parcel.readFloat();
        this.f72643f = parcel.readFloat();
        this.f72644g = parcel.readFloat();
        this.f72645h = parcel.readFloat();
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
        if (!(obj instanceof DrawRectActionArg) || !super.equals(obj)) {
            return false;
        }
        DrawRectActionArg drawRectActionArg = (DrawRectActionArg) obj;
        return Float.compare(drawRectActionArg.f72642e, this.f72642e) == 0 && Float.compare(drawRectActionArg.f72643f, this.f72643f) == 0 && Float.compare(drawRectActionArg.f72644g, this.f72644g) == 0 && Float.compare(drawRectActionArg.f72645h, this.f72645h) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72642e), Float.valueOf(this.f72643f), Float.valueOf(this.f72644g), Float.valueOf(this.f72645h));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72642e);
        parcel.writeFloat(this.f72643f);
        parcel.writeFloat(this.f72644g);
        parcel.writeFloat(this.f72645h);
    }
}
