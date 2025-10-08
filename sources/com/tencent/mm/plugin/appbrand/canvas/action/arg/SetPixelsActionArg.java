package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.g0;

/* loaded from: classes8.dex */
public class SetPixelsActionArg extends BaseDrawActionArg {
    public static final Parcelable.Creator<SetPixelsActionArg> CREATOR = new g0();

    /* renamed from: e, reason: collision with root package name */
    public int f72698e;

    /* renamed from: f, reason: collision with root package name */
    public int f72699f;

    /* renamed from: g, reason: collision with root package name */
    public int f72700g;

    /* renamed from: h, reason: collision with root package name */
    public int f72701h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f72702i;

    public SetPixelsActionArg(Parcel parcel) {
        super(parcel);
        this.f72702i = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72698e = parcel.readInt();
        this.f72699f = parcel.readInt();
        this.f72700g = parcel.readInt();
        this.f72701h = parcel.readInt();
        this.f72702i = (Bitmap) parcel.readParcelable(SetPixelsActionArg.class.getClassLoader());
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
        if (!(obj instanceof SetPixelsActionArg) || !super.equals(obj)) {
            return false;
        }
        SetPixelsActionArg setPixelsActionArg = (SetPixelsActionArg) obj;
        return this.f72698e == setPixelsActionArg.f72698e && this.f72699f == setPixelsActionArg.f72699f && this.f72700g == setPixelsActionArg.f72700g && this.f72701h == setPixelsActionArg.f72701h && Objects.equals(this.f72702i, setPixelsActionArg.f72702i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f72698e), Integer.valueOf(this.f72699f), Integer.valueOf(this.f72700g), Integer.valueOf(this.f72701h), this.f72702i);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeInt(this.f72698e);
        parcel.writeInt(this.f72699f);
        parcel.writeInt(this.f72700g);
        parcel.writeInt(this.f72701h);
        parcel.writeParcelable(this.f72702i, i16);
    }
}
