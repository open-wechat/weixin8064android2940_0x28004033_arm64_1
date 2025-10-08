package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import w11.i;
import y11.q;

/* loaded from: classes8.dex */
public class RealSetStrokeStyleActionRadialArg extends RealSetStrokeStyleActionArg {
    public static final Parcelable.Creator<RealSetStrokeStyleActionRadialArg> CREATOR = new q();

    /* renamed from: e, reason: collision with root package name */
    public float f72675e;

    /* renamed from: f, reason: collision with root package name */
    public float f72676f;

    /* renamed from: g, reason: collision with root package name */
    public float f72677g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f72678h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f72679i;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean a(i iVar, Canvas canvas) {
        if (this.f72678h == null || this.f72679i == null) {
            return false;
        }
        iVar.f388312a.setShader(new RadialGradient(this.f72675e, this.f72676f, this.f72677g, this.f72678h, this.f72679i, Shader.TileMode.CLAMP));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72675e = parcel.readFloat();
        this.f72676f = parcel.readFloat();
        this.f72677g = parcel.readFloat();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            int[] iArr = new int[i16];
            this.f72678h = iArr;
            parcel.readIntArray(iArr);
        }
        int i17 = parcel.readInt();
        if (i17 > 0) {
            float[] fArr = new float[i17];
            this.f72679i = fArr;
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
        if (!(obj instanceof RealSetStrokeStyleActionRadialArg) || !super.equals(obj)) {
            return false;
        }
        RealSetStrokeStyleActionRadialArg realSetStrokeStyleActionRadialArg = (RealSetStrokeStyleActionRadialArg) obj;
        return Float.compare(realSetStrokeStyleActionRadialArg.f72675e, this.f72675e) == 0 && Float.compare(realSetStrokeStyleActionRadialArg.f72676f, this.f72676f) == 0 && Float.compare(realSetStrokeStyleActionRadialArg.f72677g, this.f72677g) == 0 && Arrays.equals(this.f72678h, realSetStrokeStyleActionRadialArg.f72678h) && Arrays.equals(this.f72679i, realSetStrokeStyleActionRadialArg.f72679i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return (((Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.f72675e), Float.valueOf(this.f72676f), Float.valueOf(this.f72677g)) * 31) + Arrays.hashCode(this.f72678h)) * 31) + Arrays.hashCode(this.f72679i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeFloat(this.f72675e);
        parcel.writeFloat(this.f72676f);
        parcel.writeFloat(this.f72677g);
        int[] iArr = this.f72678h;
        if (iArr != null) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f72678h);
        } else {
            parcel.writeInt(0);
        }
        float[] fArr = this.f72679i;
        if (fArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(fArr.length);
            parcel.writeFloatArray(this.f72679i);
        }
    }
}
