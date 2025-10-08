package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import z11.g;

/* loaded from: classes8.dex */
public class PathLineToActionArg extends BasePathActionArg {
    public static final Parcelable.Creator<PathLineToActionArg> CREATOR = new g();

    /* renamed from: e, reason: collision with root package name */
    public float f72731e;

    /* renamed from: f, reason: collision with root package name */
    public float f72732f;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72731e = parcel.readFloat();
        this.f72732f = parcel.readFloat();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof PathLineToActionArg)) {
            return false;
        }
        PathLineToActionArg pathLineToActionArg = (PathLineToActionArg) obj;
        return pathLineToActionArg.f72731e == this.f72731e && pathLineToActionArg.f72732f == this.f72732f;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.path.BasePathActionArg, com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72731e);
        parcel.writeFloat(this.f72732f);
    }
}
