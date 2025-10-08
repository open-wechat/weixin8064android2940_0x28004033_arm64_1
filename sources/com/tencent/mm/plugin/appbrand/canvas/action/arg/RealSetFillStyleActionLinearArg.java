package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import w11.i;
import y11.j;

/* loaded from: classes8.dex */
public class RealSetFillStyleActionLinearArg extends RealSetFillStyleActionArg {
    public static final Parcelable.Creator<RealSetFillStyleActionLinearArg> CREATOR = new j();

    /* renamed from: e, reason: collision with root package name */
    public float f72654e;

    /* renamed from: f, reason: collision with root package name */
    public float f72655f;

    /* renamed from: g, reason: collision with root package name */
    public float f72656g;

    /* renamed from: h, reason: collision with root package name */
    public float f72657h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f72658i;

    /* renamed from: m, reason: collision with root package name */
    public float[] f72659m;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean a(i iVar, Canvas canvas) {
        if (this.f72658i == null || this.f72659m == null) {
            return false;
        }
        iVar.f388313b.setShader(new LinearGradient(this.f72654e, this.f72655f, this.f72656g, this.f72657h, this.f72658i, this.f72659m, Shader.TileMode.CLAMP));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72654e = parcel.readFloat();
        this.f72655f = parcel.readFloat();
        this.f72656g = parcel.readFloat();
        this.f72657h = parcel.readFloat();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            int[] iArr = new int[i16];
            this.f72658i = iArr;
            parcel.readIntArray(iArr);
        }
        int i17 = parcel.readInt();
        if (i17 > 0) {
            float[] fArr = new float[i17];
            this.f72659m = fArr;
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
        if (!(obj instanceof RealSetFillStyleActionLinearArg) || !super.equals(obj)) {
            return false;
        }
        RealSetFillStyleActionLinearArg realSetFillStyleActionLinearArg = (RealSetFillStyleActionLinearArg) obj;
        return Float.compare(realSetFillStyleActionLinearArg.f72654e, this.f72654e) == 0 && Float.compare(realSetFillStyleActionLinearArg.f72655f, this.f72655f) == 0 && Float.compare(realSetFillStyleActionLinearArg.f72656g, this.f72656g) == 0 && Float.compare(realSetFillStyleActionLinearArg.f72657h, this.f72657h) == 0 && Arrays.equals(this.f72658i, realSetFillStyleActionLinearArg.f72658i) && Arrays.equals(this.f72659m, realSetFillStyleActionLinearArg.f72659m);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return (((Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72654e), Float.valueOf(this.f72655f), Float.valueOf(this.f72656g), Float.valueOf(this.f72657h)) * 31) + Arrays.hashCode(this.f72658i)) * 31) + Arrays.hashCode(this.f72659m);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72654e);
        parcel.writeFloat(this.f72655f);
        parcel.writeFloat(this.f72656g);
        parcel.writeFloat(this.f72657h);
        int[] iArr = this.f72658i;
        if (iArr != null) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f72658i);
        } else {
            parcel.writeInt(0);
        }
        float[] fArr = this.f72659m;
        if (fArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(fArr.length);
            parcel.writeFloatArray(this.f72659m);
        }
    }
}
