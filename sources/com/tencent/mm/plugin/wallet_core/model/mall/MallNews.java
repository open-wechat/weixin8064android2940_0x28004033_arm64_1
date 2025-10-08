package com.tencent.mm.plugin.wallet_core.model.mall;

import android.os.Parcel;
import android.os.Parcelable;
import sf4.e;

/* loaded from: classes9.dex */
public class MallNews implements Parcelable {
    public static final Parcelable.Creator<MallNews> CREATOR = new e();

    /* renamed from: d */
    public String f169801d;

    /* renamed from: e */
    public String f169802e;

    /* renamed from: f */
    public final String f169803f;

    /* renamed from: g */
    public String f169804g;

    /* renamed from: h */
    public String f169805h;

    /* renamed from: i */
    public String f169806i;

    /* renamed from: m */
    public String f169807m;

    /* renamed from: n */
    public String f169808n;

    /* renamed from: o */
    public int f169809o;

    /* renamed from: p */
    public String f169810p;

    /* renamed from: q */
    public int f169811q;

    /* renamed from: r */
    public String f169812r;

    /* renamed from: s */
    public int f169813s;

    /* renamed from: t */
    public String f169814t;

    /* renamed from: u */
    public String f169815u;

    /* renamed from: v */
    public int f169816v;

    /* renamed from: w */
    public int f169817w;

    public MallNews(String str) {
        this.f169801d = "0";
        this.f169802e = "0";
        this.f169803f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj instanceof MallNews) {
            MallNews mallNews = (MallNews) obj;
            String str2 = this.f169803f;
            if (str2 != null && str2.equals(mallNews.f169803f) && (str = this.f169804g) != null && str.equals(mallNews.f169804g)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("functionId : %s, activityId : %s, ticket : %s, activityMsg : %s, activityLink : %s, activityIconLink : %s, showFlag : %s, orgStr : %s, activityTips: %s, activityType: %d, activityUrl: %s, walletRegion: %d", this.f169803f, this.f169804g, this.f169805h, this.f169806i, this.f169807m, this.f169808n, this.f169801d, this.f169812r, this.f169810p, Integer.valueOf(this.f169813s), this.f169814t, Integer.valueOf(this.f169817w));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169803f);
        parcel.writeString(this.f169804g);
        parcel.writeString(this.f169805h);
        parcel.writeString(this.f169806i);
        parcel.writeString(this.f169807m);
        parcel.writeString(this.f169808n);
        parcel.writeInt(this.f169809o);
        parcel.writeString(this.f169810p);
        parcel.writeString(this.f169801d);
        parcel.writeString(this.f169802e);
        parcel.writeInt(this.f169816v);
        parcel.writeString(this.f169812r);
        parcel.writeInt(this.f169813s);
        parcel.writeString(this.f169814t);
        parcel.writeInt(this.f169817w);
    }

    public MallNews(Parcel parcel) {
        this.f169801d = "0";
        this.f169802e = "0";
        this.f169803f = parcel.readString();
        this.f169804g = parcel.readString();
        this.f169805h = parcel.readString();
        this.f169806i = parcel.readString();
        this.f169807m = parcel.readString();
        this.f169808n = parcel.readString();
        this.f169809o = parcel.readInt();
        this.f169810p = parcel.readString();
        this.f169801d = parcel.readString();
        this.f169802e = parcel.readString();
        this.f169816v = parcel.readInt();
        this.f169812r = parcel.readString();
        this.f169813s = parcel.readInt();
        this.f169814t = parcel.readString();
        this.f169817w = parcel.readInt();
    }
}
