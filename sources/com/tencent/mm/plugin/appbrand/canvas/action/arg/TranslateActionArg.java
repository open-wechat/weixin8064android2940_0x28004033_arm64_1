package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.m0;

/* loaded from: classes8.dex */
public class TranslateActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<TranslateActionArg> CREATOR = new m0();

    /* renamed from: e */
    public float f72716e;

    /* renamed from: f */
    public float f72717f;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72716e = parcel.readFloat();
        this.f72717f = parcel.readFloat();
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
        if (!(obj instanceof TranslateActionArg) || !super.equals(obj)) {
            return false;
        }
        TranslateActionArg translateActionArg = (TranslateActionArg) obj;
        return Float.compare(translateActionArg.f72716e, this.f72716e) == 0 && Float.compare(translateActionArg.f72717f, this.f72717f) == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72716e), Float.valueOf(this.f72717f));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72716e);
        parcel.writeFloat(this.f72717f);
    }
}
