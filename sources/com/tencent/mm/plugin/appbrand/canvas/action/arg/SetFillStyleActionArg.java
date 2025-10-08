package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import w11.i;
import y11.u;

/* loaded from: classes8.dex */
public class SetFillStyleActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetFillStyleActionArg> CREATOR = new u();

    /* renamed from: e, reason: collision with root package name */
    public RealSetFillStyleActionArg f72684e;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean a(i iVar, Canvas canvas) {
        RealSetFillStyleActionArg realSetFillStyleActionArg = this.f72684e;
        if (realSetFillStyleActionArg == null) {
            return false;
        }
        return realSetFillStyleActionArg.a(iVar, canvas);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72684e = (RealSetFillStyleActionArg) parcel.readParcelable(SetFillStyleActionArg.class.getClassLoader());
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
        if ((obj instanceof SetFillStyleActionArg) && super.equals(obj)) {
            return Objects.equals(this.f72684e, ((SetFillStyleActionArg) obj).f72684e);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f72684e);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeParcelable(this.f72684e, i16);
    }
}
