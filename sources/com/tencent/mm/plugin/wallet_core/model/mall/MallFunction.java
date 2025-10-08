package com.tencent.mm.plugin.wallet_core.model.mall;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import sf4.b;

/* loaded from: classes10.dex */
public class MallFunction implements Parcelable {
    public static final Parcelable.Creator<MallFunction> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public String f169789d;

    /* renamed from: e, reason: collision with root package name */
    public String f169790e;

    /* renamed from: f, reason: collision with root package name */
    public String f169791f;

    /* renamed from: g, reason: collision with root package name */
    public String f169792g;

    /* renamed from: h, reason: collision with root package name */
    public String f169793h;

    /* renamed from: i, reason: collision with root package name */
    public String f169794i;

    /* renamed from: m, reason: collision with root package name */
    public String f169795m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f169796n;

    /* renamed from: o, reason: collision with root package name */
    public MallNews f169797o;

    /* renamed from: p, reason: collision with root package name */
    public int f169798p;

    /* renamed from: q, reason: collision with root package name */
    public String f169799q;

    /* renamed from: r, reason: collision with root package name */
    public int f169800r;

    public MallFunction() {
        this.f169800r = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169789d);
        parcel.writeString(this.f169790e);
        parcel.writeString(this.f169791f);
        parcel.writeString(this.f169792g);
        parcel.writeString(this.f169793h);
        parcel.writeString(this.f169794i);
        parcel.writeString(this.f169795m);
        parcel.writeStringList(this.f169796n);
        parcel.writeParcelable(this.f169797o, i16);
        parcel.writeInt(this.f169798p);
        parcel.writeString(this.f169799q);
        parcel.writeInt(this.f169800r);
    }

    public MallFunction(Parcel parcel) {
        this.f169800r = 0;
        this.f169789d = parcel.readString();
        this.f169790e = parcel.readString();
        this.f169791f = parcel.readString();
        this.f169792g = parcel.readString();
        this.f169793h = parcel.readString();
        this.f169794i = parcel.readString();
        this.f169795m = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f169796n = arrayList;
        parcel.readStringList(arrayList);
        this.f169797o = (MallNews) parcel.readParcelable(MallNews.class.getClassLoader());
        this.f169798p = parcel.readInt();
        this.f169799q = parcel.readString();
        this.f169800r = parcel.readInt();
    }
}
