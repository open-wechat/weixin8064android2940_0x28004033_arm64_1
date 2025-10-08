package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import z11.i;

/* loaded from: classes12.dex */
public class PathQuadraticCurveToActionArg extends BasePathActionArg {
    public static final Parcelable.Creator<PathQuadraticCurveToActionArg> CREATOR = new i();

    /* renamed from: e, reason: collision with root package name */
    public float f72735e;

    /* renamed from: f, reason: collision with root package name */
    public float f72736f;

    /* renamed from: g, reason: collision with root package name */
    public float f72737g;

    /* renamed from: h, reason: collision with root package name */
    public float f72738h;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72735e = parcel.readFloat();
        this.f72736f = parcel.readFloat();
        this.f72737g = parcel.readFloat();
        this.f72738h = parcel.readFloat();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathQuadraticCurveToActionArg)) {
            return false;
        }
        PathQuadraticCurveToActionArg pathQuadraticCurveToActionArg = (PathQuadraticCurveToActionArg) obj;
        return pathQuadraticCurveToActionArg.f72735e == this.f72735e && pathQuadraticCurveToActionArg.f72736f == this.f72736f && pathQuadraticCurveToActionArg.f72737g == this.f72737g && pathQuadraticCurveToActionArg.f72738h == this.f72738h;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72735e);
        parcel.writeFloat(this.f72736f);
        parcel.writeFloat(this.f72737g);
        parcel.writeFloat(this.f72738h);
    }
}
