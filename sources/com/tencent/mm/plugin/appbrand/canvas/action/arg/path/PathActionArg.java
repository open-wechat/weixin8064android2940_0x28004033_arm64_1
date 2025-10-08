package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;

/* loaded from: classes12.dex */
public abstract class PathActionArg extends BasePathActionArg {

    /* renamed from: e, reason: collision with root package name */
    public float f72718e;

    /* renamed from: f, reason: collision with root package name */
    public float f72719f;

    /* renamed from: g, reason: collision with root package name */
    public float f72720g;

    /* renamed from: h, reason: collision with root package name */
    public float f72721h;

    /* renamed from: i, reason: collision with root package name */
    public float f72722i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f72723m;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72718e = parcel.readFloat();
        this.f72719f = parcel.readFloat();
        this.f72720g = parcel.readFloat();
        this.f72721h = parcel.readFloat();
        this.f72722i = parcel.readFloat();
        this.f72723m = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathActionArg)) {
            return false;
        }
        PathActionArg pathActionArg = (PathActionArg) obj;
        return pathActionArg.f72718e == this.f72718e && pathActionArg.f72719f == this.f72719f && pathActionArg.f72720g == this.f72720g && pathActionArg.f72721h == this.f72721h && pathActionArg.f72723m == this.f72723m;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72718e);
        parcel.writeFloat(this.f72719f);
        parcel.writeFloat(this.f72720g);
        parcel.writeFloat(this.f72721h);
        parcel.writeFloat(this.f72722i);
        parcel.writeInt(this.f72723m ? 1 : 0);
    }
}
