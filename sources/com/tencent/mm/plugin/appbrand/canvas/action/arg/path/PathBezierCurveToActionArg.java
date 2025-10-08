package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import z11.e;

/* loaded from: classes12.dex */
public class PathBezierCurveToActionArg extends BasePathActionArg {
    public static final Parcelable.Creator<PathBezierCurveToActionArg> CREATOR = new e();

    /* renamed from: e, reason: collision with root package name */
    public float f72725e;

    /* renamed from: f, reason: collision with root package name */
    public float f72726f;

    /* renamed from: g, reason: collision with root package name */
    public float f72727g;

    /* renamed from: h, reason: collision with root package name */
    public float f72728h;

    /* renamed from: i, reason: collision with root package name */
    public float f72729i;

    /* renamed from: m, reason: collision with root package name */
    public float f72730m;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72725e = parcel.readFloat();
        this.f72726f = parcel.readFloat();
        this.f72727g = parcel.readFloat();
        this.f72728h = parcel.readFloat();
        this.f72729i = parcel.readFloat();
        this.f72730m = parcel.readFloat();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathBezierCurveToActionArg)) {
            return false;
        }
        PathBezierCurveToActionArg pathBezierCurveToActionArg = (PathBezierCurveToActionArg) obj;
        return pathBezierCurveToActionArg.f72725e == this.f72725e && pathBezierCurveToActionArg.f72726f == this.f72726f && pathBezierCurveToActionArg.f72727g == this.f72727g && pathBezierCurveToActionArg.f72728h == this.f72728h && pathBezierCurveToActionArg.f72729i == this.f72729i && pathBezierCurveToActionArg.f72730m == this.f72730m;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72725e);
        parcel.writeFloat(this.f72726f);
        parcel.writeFloat(this.f72727g);
        parcel.writeFloat(this.f72728h);
        parcel.writeFloat(this.f72727g);
        parcel.writeFloat(this.f72728h);
    }
}
