package com.tencent.mm.plugin.appbrand.canvas.widget;

import android.os.Parcel;
import android.os.Parcelable;
import e21.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class DrawCanvasArg implements Parcelable {
    public static final Parcelable.Creator<DrawCanvasArg> CREATOR = new c();

    /* renamed from: d */
    public final boolean f72743d;

    /* renamed from: e */
    public final String f72744e;

    /* renamed from: f */
    public final List f72745f;

    /* renamed from: g */
    public final long f72746g;

    /* renamed from: h */
    public final boolean f72747h;

    public DrawCanvasArg(Parcel parcel) {
        this.f72745f = new ArrayList();
        this.f72743d = parcel.readInt() == 1;
        this.f72744e = parcel.readString();
        this.f72745f = parcel.readArrayList(DrawCanvasArg.class.getClassLoader());
        this.f72746g = parcel.readLong();
        this.f72747h = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72743d ? 1 : 0);
        parcel.writeString(this.f72744e);
        parcel.writeList(this.f72745f);
        parcel.writeLong(this.f72746g);
        parcel.writeInt(this.f72747h ? 1 : 0);
    }
}
