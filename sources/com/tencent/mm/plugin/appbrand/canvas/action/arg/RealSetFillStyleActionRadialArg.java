package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import w11.i;
import y11.m;

/* loaded from: classes8.dex */
public class RealSetFillStyleActionRadialArg extends RealSetFillStyleActionArg {
    public static final Parcelable.Creator<RealSetFillStyleActionRadialArg> CREATOR = new m();

    /* renamed from: e, reason: collision with root package name */
    public float f72663e;

    /* renamed from: f, reason: collision with root package name */
    public float f72664f;

    /* renamed from: g, reason: collision with root package name */
    public float f72665g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f72666h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f72667i;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean a(i iVar, Canvas canvas) {
        if (this.f72666h == null || this.f72667i == null) {
            return false;
        }
        iVar.f388313b.setShader(new RadialGradient(this.f72663e, this.f72664f, this.f72665g, this.f72666h, this.f72667i, Shader.TileMode.CLAMP));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72663e = parcel.readFloat();
        this.f72664f = parcel.readFloat();
        this.f72665g = parcel.readFloat();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            int[] iArr = new int[i16];
            this.f72666h = iArr;
            parcel.readIntArray(iArr);
        }
        int i17 = parcel.readInt();
        if (i17 > 0) {
            float[] fArr = new float[i17];
            this.f72667i = fArr;
            parcel.readFloatArray(fArr);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.RealSetFillStyleActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealSetFillStyleActionRadialArg) || !super.equals(obj)) {
            return false;
        }
        RealSetFillStyleActionRadialArg realSetFillStyleActionRadialArg = (RealSetFillStyleActionRadialArg) obj;
        return Float.compare(realSetFillStyleActionRadialArg.f72663e, this.f72663e) == 0 && Float.compare(realSetFillStyleActionRadialArg.f72664f, this.f72664f) == 0 && Float.compare(realSetFillStyleActionRadialArg.f72665g, this.f72665g) == 0 && Arrays.equals(this.f72666h, realSetFillStyleActionRadialArg.f72666h) && Arrays.equals(this.f72667i, realSetFillStyleActionRadialArg.f72667i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return (((Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72663e), Float.valueOf(this.f72664f), Float.valueOf(this.f72665g)) * 31) + Arrays.hashCode(this.f72666h)) * 31) + Arrays.hashCode(this.f72667i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72663e);
        parcel.writeFloat(this.f72664f);
        parcel.writeFloat(this.f72665g);
        int[] iArr = this.f72666h;
        if (iArr != null) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f72666h);
        } else {
            parcel.writeInt(0);
        }
        float[] fArr = this.f72667i;
        if (fArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(fArr.length);
            parcel.writeFloatArray(this.f72667i);
        }
    }
}
