package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import w11.i;
import y11.o;

/* loaded from: classes8.dex */
public class RealSetStrokeStyleActionLinearArg extends RealSetStrokeStyleActionArg {
    public static final Parcelable.Creator<RealSetStrokeStyleActionLinearArg> CREATOR = new o();

    /* renamed from: e, reason: collision with root package name */
    public float f72668e;

    /* renamed from: f, reason: collision with root package name */
    public float f72669f;

    /* renamed from: g, reason: collision with root package name */
    public float f72670g;

    /* renamed from: h, reason: collision with root package name */
    public float f72671h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f72672i;

    /* renamed from: m, reason: collision with root package name */
    public float[] f72673m;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean a(i iVar, Canvas canvas) {
        if (this.f72672i == null || this.f72673m == null) {
            return false;
        }
        iVar.f388312a.setShader(new LinearGradient(this.f72668e, this.f72669f, this.f72670g, this.f72671h, this.f72672i, this.f72673m, Shader.TileMode.CLAMP));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72668e = parcel.readFloat();
        this.f72669f = parcel.readFloat();
        this.f72670g = parcel.readFloat();
        this.f72671h = parcel.readFloat();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            int[] iArr = new int[i16];
            this.f72672i = iArr;
            parcel.readIntArray(iArr);
        }
        int i17 = parcel.readInt();
        if (i17 > 0) {
            float[] fArr = new float[i17];
            this.f72673m = fArr;
            parcel.readFloatArray(fArr);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.RealSetStrokeStyleActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealSetStrokeStyleActionLinearArg) || !super.equals(obj)) {
            return false;
        }
        RealSetStrokeStyleActionLinearArg realSetStrokeStyleActionLinearArg = (RealSetStrokeStyleActionLinearArg) obj;
        return Float.compare(realSetStrokeStyleActionLinearArg.f72668e, this.f72668e) == 0 && Float.compare(realSetStrokeStyleActionLinearArg.f72669f, this.f72669f) == 0 && Float.compare(realSetStrokeStyleActionLinearArg.f72670g, this.f72670g) == 0 && Float.compare(realSetStrokeStyleActionLinearArg.f72671h, this.f72671h) == 0 && Arrays.equals(this.f72672i, realSetStrokeStyleActionLinearArg.f72672i) && Arrays.equals(this.f72673m, realSetStrokeStyleActionLinearArg.f72673m);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return (((Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72668e), Float.valueOf(this.f72669f), Float.valueOf(this.f72670g), Float.valueOf(this.f72671h)) * 31) + Arrays.hashCode(this.f72672i)) * 31) + Arrays.hashCode(this.f72673m);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72668e);
        parcel.writeFloat(this.f72669f);
        parcel.writeFloat(this.f72670g);
        parcel.writeFloat(this.f72671h);
        int[] iArr = this.f72672i;
        if (iArr != null) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f72672i);
        } else {
            parcel.writeInt(0);
        }
        float[] fArr = this.f72673m;
        if (fArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(fArr.length);
            parcel.writeFloatArray(this.f72673m);
        }
    }
}
