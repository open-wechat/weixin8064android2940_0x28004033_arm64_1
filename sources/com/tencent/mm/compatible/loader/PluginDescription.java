package com.tencent.mm.compatible.loader;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import xn.c;

/* loaded from: classes.dex */
public class PluginDescription implements Parcelable, Serializable {
    public static final Parcelable.Creator<PluginDescription> CREATOR = new c();

    /* renamed from: d */
    public final String f61682d;

    /* renamed from: e */
    public final String f61683e;

    /* renamed from: f */
    public final String f61684f;

    /* renamed from: g */
    public final String f61685g;

    /* renamed from: h */
    public final int f61686h;

    /* renamed from: i */
    public final int f61687i;

    public PluginDescription(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.f61682d = string;
        String string2 = parcel.readString();
        string2.getClass();
        this.f61683e = string2;
        String string3 = parcel.readString();
        string3.getClass();
        this.f61684f = string3;
        String string4 = parcel.readString();
        string4.getClass();
        this.f61685g = string4;
        this.f61686h = parcel.readInt();
        this.f61687i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("PluginDescription = [name=%s, url=%s, md5=%s, version=%s, size=%d, downloadType=%d]", this.f61682d, this.f61683e, this.f61684f, this.f61685g, Integer.valueOf(this.f61686h), Integer.valueOf(this.f61687i));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f61682d);
        parcel.writeString(this.f61683e);
        parcel.writeString(this.f61684f);
        parcel.writeString(this.f61685g);
        parcel.writeInt(this.f61686h);
        parcel.writeInt(this.f61687i);
    }
}
