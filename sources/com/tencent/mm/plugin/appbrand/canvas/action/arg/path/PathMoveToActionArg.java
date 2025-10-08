package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import z11.h;

/* loaded from: classes8.dex */
public class PathMoveToActionArg extends BasePathActionArg {
    public static final Parcelable.Creator<PathMoveToActionArg> CREATOR = new h();

    /* renamed from: e, reason: collision with root package name */
    public float f72733e;

    /* renamed from: f, reason: collision with root package name */
    public float f72734f;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72733e = parcel.readFloat();
        this.f72734f = parcel.readFloat();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathMoveToActionArg)) {
            return false;
        }
        PathMoveToActionArg pathMoveToActionArg = (PathMoveToActionArg) obj;
        return pathMoveToActionArg.f72733e == this.f72733e && pathMoveToActionArg.f72734f == this.f72734f;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72733e);
        parcel.writeFloat(this.f72734f);
    }
}
