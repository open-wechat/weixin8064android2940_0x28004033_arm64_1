package com.tencent.mm.plugin.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ImageQBarDataBean implements Parcelable {
    public static final Parcelable.Creator<ImageQBarDataBean> CREATOR = new d0();

    /* renamed from: d */
    public String f149281d;

    /* renamed from: e */
    public int f149282e;

    /* renamed from: f */
    public int f149283f;

    /* renamed from: g */
    public String f149284g;

    /* renamed from: h */
    public float f149285h;

    /* renamed from: i */
    public float f149286i;

    /* renamed from: m */
    public int f149287m;

    /* renamed from: n */
    public int f149288n;

    /* renamed from: o */
    public String f149289o;

    /* renamed from: p */
    public int f149290p;

    /* renamed from: q */
    public boolean f149291q;

    /* renamed from: r */
    public ArrayList f149292r;

    public ImageQBarDataBean(Parcel parcel) {
        this.f149281d = parcel.readString();
        this.f149282e = parcel.readInt();
        this.f149283f = parcel.readInt();
        this.f149284g = parcel.readString();
        this.f149285h = parcel.readFloat();
        this.f149286i = parcel.readFloat();
        this.f149287m = parcel.readInt();
        this.f149288n = parcel.readInt();
        this.f149289o = parcel.readString();
        this.f149290p = parcel.readInt();
        this.f149291q = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f149281d);
        parcel.writeInt(this.f149282e);
        parcel.writeInt(this.f149283f);
        parcel.writeString(this.f149284g);
        parcel.writeFloat(this.f149285h);
        parcel.writeFloat(this.f149286i);
        parcel.writeInt(this.f149287m);
        parcel.writeInt(this.f149288n);
        parcel.writeString(this.f149289o);
        parcel.writeInt(this.f149290p);
        parcel.writeByte(this.f149291q ? (byte) 1 : (byte) 0);
    }
}
