package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import z11.j;

/* loaded from: classes12.dex */
public class PathRectActionArg extends BasePathActionArg {
    public static final Parcelable.Creator<PathRectActionArg> CREATOR = new j();

    /* renamed from: e, reason: collision with root package name */
    public float f72739e;

    /* renamed from: f, reason: collision with root package name */
    public float f72740f;

    /* renamed from: g, reason: collision with root package name */
    public float f72741g;

    /* renamed from: h, reason: collision with root package name */
    public float f72742h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72739e = parcel.readFloat();
        this.f72740f = parcel.readFloat();
        this.f72741g = parcel.readFloat();
        this.f72742h = parcel.readFloat();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathRectActionArg)) {
            return false;
        }
        PathRectActionArg pathRectActionArg = (PathRectActionArg) obj;
        return pathRectActionArg.f72739e == this.f72739e && pathRectActionArg.f72740f == this.f72740f && pathRectActionArg.f72741g == this.f72741g && pathRectActionArg.f72742h == this.f72742h;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72739e);
        parcel.writeFloat(this.f72740f);
        parcel.writeFloat(this.f72741g);
        parcel.writeFloat(this.f72742h);
    }
}
