package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.e;

/* loaded from: classes8.dex */
public class DrawImageActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<DrawImageActionArg> CREATOR = new e();

    /* renamed from: e */
    public int f72632e;

    /* renamed from: f */
    public String f72633f;

    /* renamed from: g */
    public float f72634g;

    /* renamed from: h */
    public float f72635h;

    /* renamed from: i */
    public float f72636i;

    /* renamed from: m */
    public float f72637m;

    /* renamed from: n */
    public int f72638n;

    /* renamed from: o */
    public int f72639o;

    /* renamed from: p */
    public int f72640p;

    /* renamed from: q */
    public int f72641q;

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72632e = parcel.readInt();
        this.f72633f = parcel.readString();
        this.f72634g = parcel.readFloat();
        this.f72635h = parcel.readFloat();
        this.f72636i = parcel.readFloat();
        this.f72637m = parcel.readFloat();
        this.f72638n = parcel.readInt();
        this.f72639o = parcel.readInt();
        this.f72640p = parcel.readInt();
        this.f72641q = parcel.readInt();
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
        if (!(obj instanceof DrawImageActionArg) || !super.equals(obj)) {
            return false;
        }
        DrawImageActionArg drawImageActionArg = (DrawImageActionArg) obj;
        return this.f72632e == drawImageActionArg.f72632e && Float.compare(drawImageActionArg.f72634g, this.f72634g) == 0 && Float.compare(drawImageActionArg.f72635h, this.f72635h) == 0 && Float.compare(drawImageActionArg.f72636i, this.f72636i) == 0 && Float.compare(drawImageActionArg.f72637m, this.f72637m) == 0 && this.f72638n == drawImageActionArg.f72638n && this.f72639o == drawImageActionArg.f72639o && this.f72640p == drawImageActionArg.f72640p && this.f72641q == drawImageActionArg.f72641q && Objects.equals(this.f72633f, drawImageActionArg.f72633f);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f72632e), this.f72633f, Float.valueOf(this.f72634g), Float.valueOf(this.f72635h), Float.valueOf(this.f72636i), Float.valueOf(this.f72637m), Integer.valueOf(this.f72638n), Integer.valueOf(this.f72639o), Integer.valueOf(this.f72640p), Integer.valueOf(this.f72641q));
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeInt(this.f72632e);
        parcel.writeString(this.f72633f);
        parcel.writeFloat(this.f72634g);
        parcel.writeFloat(this.f72635h);
        parcel.writeFloat(this.f72636i);
        parcel.writeFloat(this.f72637m);
        parcel.writeInt(this.f72638n);
        parcel.writeInt(this.f72639o);
        parcel.writeInt(this.f72640p);
        parcel.writeInt(this.f72641q);
    }
}
