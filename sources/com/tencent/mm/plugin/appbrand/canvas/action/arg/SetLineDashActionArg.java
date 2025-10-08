package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import y11.d0;

/* loaded from: classes8.dex */
public class SetLineDashActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetLineDashActionArg> CREATOR = new d0();

    /* renamed from: e, reason: collision with root package name */
    public float[] f72694e;

    /* renamed from: f, reason: collision with root package name */
    public float f72695f;

    public SetLineDashActionArg(Parcel parcel) {
        super(parcel);
        this.f72694e = null;
        this.f72695f = Float.MIN_VALUE;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            float[] fArr = new float[i16];
            this.f72694e = fArr;
            parcel.readFloatArray(fArr);
        }
        this.f72695f = parcel.readFloat();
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
        if (!(obj instanceof SetLineDashActionArg) || !super.equals(obj)) {
            return false;
        }
        SetLineDashActionArg setLineDashActionArg = (SetLineDashActionArg) obj;
        return Float.compare(setLineDashActionArg.f72695f, this.f72695f) == 0 && Arrays.equals(this.f72694e, setLineDashActionArg.f72694e);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return (Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72695f)) * 31) + Arrays.hashCode(this.f72694e);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        float[] fArr = this.f72694e;
        if (fArr != null) {
            parcel.writeInt(fArr.length);
            parcel.writeFloatArray(this.f72694e);
        }
        parcel.writeFloat(this.f72695f);
    }
}
