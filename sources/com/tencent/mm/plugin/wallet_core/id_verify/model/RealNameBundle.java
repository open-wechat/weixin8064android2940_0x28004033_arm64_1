package com.tencent.mm.plugin.wallet_core.id_verify.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import pf4.n;

/* loaded from: classes10.dex */
public class RealNameBundle implements Parcelable {
    public static final Parcelable.Creator<RealNameBundle> CREATOR = new n();
    public String A;
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public int G;
    public String H;
    public int I;

    /* renamed from: d, reason: collision with root package name */
    public String f169404d;

    /* renamed from: e, reason: collision with root package name */
    public String f169405e;

    /* renamed from: f, reason: collision with root package name */
    public String f169406f;

    /* renamed from: g, reason: collision with root package name */
    public int f169407g;

    /* renamed from: h, reason: collision with root package name */
    public String f169408h;

    /* renamed from: i, reason: collision with root package name */
    public Profession f169409i;

    /* renamed from: m, reason: collision with root package name */
    public String f169410m;

    /* renamed from: n, reason: collision with root package name */
    public String f169411n;

    /* renamed from: o, reason: collision with root package name */
    public String f169412o;

    /* renamed from: p, reason: collision with root package name */
    public String f169413p;

    /* renamed from: q, reason: collision with root package name */
    public int f169414q;

    /* renamed from: r, reason: collision with root package name */
    public String f169415r;

    /* renamed from: s, reason: collision with root package name */
    public int f169416s;

    /* renamed from: t, reason: collision with root package name */
    public int f169417t;

    /* renamed from: u, reason: collision with root package name */
    public int f169418u;

    /* renamed from: v, reason: collision with root package name */
    public String f169419v;

    /* renamed from: w, reason: collision with root package name */
    public int f169420w;

    /* renamed from: x, reason: collision with root package name */
    public int f169421x;

    /* renamed from: y, reason: collision with root package name */
    public int f169422y;

    /* renamed from: z, reason: collision with root package name */
    public String f169423z;

    public RealNameBundle(Parcel parcel) {
        this.f169404d = parcel.readString();
        this.f169405e = parcel.readString();
        this.f169406f = parcel.readString();
        this.f169407g = parcel.readInt();
        this.f169408h = parcel.readString();
        this.f169409i = (Profession) parcel.readParcelable(Profession.class.getClassLoader());
        this.f169410m = parcel.readString();
        this.f169411n = parcel.readString();
        this.f169412o = parcel.readString();
        this.f169413p = parcel.readString();
        this.f169414q = parcel.readInt();
        this.f169415r = parcel.readString();
        this.f169416s = parcel.readInt();
        this.f169417t = parcel.readInt();
        this.f169418u = parcel.readInt();
        this.f169419v = parcel.readString();
        this.f169420w = parcel.readInt();
        this.f169421x = parcel.readInt();
        this.f169422y = parcel.readInt();
        this.f169423z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.readString();
        this.I = parcel.readInt();
    }

    public void a(Map map) {
        map.put("detail_address", this.C);
        map.put("phone_no", this.H);
        map.put("sex", String.valueOf(this.I));
        map.put("nationality", this.f169423z);
        map.put("birth_date", this.f169419v);
        Profession profession = this.f169409i;
        map.put("profession_name", profession != null ? profession.f169402d : "");
        map.put("user_country", this.f169410m);
        map.put("user_province", this.f169411n);
        map.put("user_city", this.f169412o);
        map.put("cre_expire_date", this.f169415r);
        map.put("creid_renewal", String.valueOf(this.f169414q));
        map.put("cre_effect_date", this.D);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169404d);
        parcel.writeString(this.f169405e);
        parcel.writeString(this.f169406f);
        parcel.writeInt(this.f169407g);
        parcel.writeString(this.f169408h);
        parcel.writeParcelable(this.f169409i, 1);
        parcel.writeString(this.f169410m);
        parcel.writeString(this.f169411n);
        parcel.writeString(this.f169412o);
        parcel.writeString(this.f169413p);
        parcel.writeInt(this.f169414q);
        parcel.writeString(this.f169415r);
        parcel.writeInt(this.f169416s);
        parcel.writeInt(this.f169417t);
        parcel.writeInt(this.f169418u);
        parcel.writeString(this.f169419v);
        parcel.writeInt(this.f169420w);
        parcel.writeInt(this.f169421x);
        parcel.writeInt(this.f169422y);
        parcel.writeString(this.f169423z);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeString(this.H);
        parcel.writeInt(this.I);
    }
}
