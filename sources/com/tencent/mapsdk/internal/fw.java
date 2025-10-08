package com.tencent.mapsdk.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class fw implements Parcelable {
    public static final Parcelable.Creator<fw> CREATOR = new Parcelable.Creator<fw>() { // from class: com.tencent.mapsdk.internal.fw.1
        private static fw a(Parcel parcel) {
            return new fw(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ fw createFromParcel(Parcel parcel) {
            return new fw(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ fw[] newArray(int i16) {
            return new fw[i16];
        }

        private static fw[] a(int i16) {
            return new fw[i16];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public int f30911a;

    /* renamed from: b, reason: collision with root package name */
    public String f30912b;

    /* renamed from: c, reason: collision with root package name */
    public int f30913c;

    /* renamed from: d, reason: collision with root package name */
    public int f30914d;

    /* renamed from: e, reason: collision with root package name */
    public float f30915e;

    /* renamed from: f, reason: collision with root package name */
    public float f30916f;

    /* renamed from: g, reason: collision with root package name */
    public float f30917g;

    /* renamed from: h, reason: collision with root package name */
    public String f30918h;

    /* renamed from: i, reason: collision with root package name */
    public int f30919i;

    /* renamed from: j, reason: collision with root package name */
    public int f30920j;

    /* renamed from: k, reason: collision with root package name */
    public String f30921k;

    /* renamed from: l, reason: collision with root package name */
    public float f30922l;

    /* renamed from: m, reason: collision with root package name */
    public float f30923m;

    /* renamed from: n, reason: collision with root package name */
    public int f30924n;

    /* renamed from: o, reason: collision with root package name */
    public int f30925o;

    /* renamed from: p, reason: collision with root package name */
    public int f30926p;

    /* renamed from: q, reason: collision with root package name */
    public int f30927q;

    /* renamed from: r, reason: collision with root package name */
    public int f30928r;

    /* renamed from: s, reason: collision with root package name */
    public int f30929s;

    /* renamed from: t, reason: collision with root package name */
    public int f30930t;

    /* renamed from: u, reason: collision with root package name */
    public LatLng f30931u;

    public fw() {
        this.f30915e = 0.5f;
        this.f30916f = 0.5f;
        this.f30917g = 1.0f;
        this.f30924n = 0;
        this.f30925o = 3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f30911a);
        parcel.writeString(this.f30912b);
        parcel.writeInt(this.f30913c);
        parcel.writeInt(this.f30914d);
        parcel.writeFloat(this.f30915e);
        parcel.writeFloat(this.f30916f);
        parcel.writeFloat(this.f30917g);
        parcel.writeString(this.f30918h);
        parcel.writeInt(this.f30919i);
        parcel.writeInt(this.f30920j);
        parcel.writeString(this.f30921k);
        parcel.writeFloat(this.f30922l);
        parcel.writeFloat(this.f30923m);
        parcel.writeInt(this.f30924n);
        parcel.writeInt(this.f30925o);
        parcel.writeInt(this.f30926p);
        parcel.writeInt(this.f30927q);
        parcel.writeInt(this.f30928r);
        parcel.writeParcelable(this.f30931u, i16);
    }

    public fw(Parcel parcel) {
        this.f30915e = 0.5f;
        this.f30916f = 0.5f;
        this.f30917g = 1.0f;
        this.f30924n = 0;
        this.f30925o = 3;
        this.f30911a = parcel.readInt();
        this.f30912b = parcel.readString();
        this.f30913c = parcel.readInt();
        this.f30914d = parcel.readInt();
        this.f30915e = parcel.readFloat();
        this.f30916f = parcel.readFloat();
        this.f30917g = parcel.readFloat();
        this.f30918h = parcel.readString();
        this.f30919i = parcel.readInt();
        this.f30920j = parcel.readInt();
        this.f30921k = parcel.readString();
        this.f30922l = parcel.readFloat();
        this.f30923m = parcel.readFloat();
        this.f30924n = parcel.readInt();
        this.f30925o = parcel.readInt();
        this.f30926p = parcel.readInt();
        this.f30927q = parcel.readInt();
        this.f30928r = parcel.readInt();
        this.f30931u = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
    }
}
