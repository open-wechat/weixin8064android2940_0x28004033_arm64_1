package com.tencent.mm.plugin.xlabeffect;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.b0;
import wm4.m4;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/xlabeffect/XEffectConfig;", "Landroid/os/Parcelable;", "xeffect-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class XEffectConfig implements Parcelable {
    public static final Parcelable.Creator<XEffectConfig> CREATOR = new m4();
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public String I;

    /* renamed from: d, reason: collision with root package name */
    public int f178380d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f178381e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f178382f;

    /* renamed from: g, reason: collision with root package name */
    public int f178383g;

    /* renamed from: h, reason: collision with root package name */
    public int f178384h;

    /* renamed from: i, reason: collision with root package name */
    public int f178385i;

    /* renamed from: m, reason: collision with root package name */
    public int f178386m;

    /* renamed from: n, reason: collision with root package name */
    public int f178387n;

    /* renamed from: o, reason: collision with root package name */
    public int f178388o;

    /* renamed from: p, reason: collision with root package name */
    public int f178389p;

    /* renamed from: q, reason: collision with root package name */
    public int f178390q;

    /* renamed from: r, reason: collision with root package name */
    public int f178391r;

    /* renamed from: s, reason: collision with root package name */
    public int f178392s;

    /* renamed from: t, reason: collision with root package name */
    public int f178393t;

    /* renamed from: u, reason: collision with root package name */
    public int f178394u;

    /* renamed from: v, reason: collision with root package name */
    public int f178395v;

    /* renamed from: w, reason: collision with root package name */
    public int f178396w;

    /* renamed from: x, reason: collision with root package name */
    public int f178397x;

    /* renamed from: y, reason: collision with root package name */
    public int f178398y;

    /* renamed from: z, reason: collision with root package name */
    public int f178399z;

    public XEffectConfig(JSONObject json) {
        o.g(json, "json");
        this.f178383g = json.optInt("skinSmooth");
        this.f178384h = json.optInt("eyeMorph");
        this.f178385i = json.optInt("faceMorph");
        this.f178386m = json.optInt("skinBright");
        this.f178387n = json.optInt("eyeBright");
        this.f178388o = json.optInt("rosy");
        this.f178389p = json.optInt("eyePouch");
        this.f178390q = json.optInt("smileFolds");
        this.f178391r = json.optInt("sharpen");
        this.f178392s = json.optInt("teethBright");
        this.f178393t = json.optInt("smallHead");
        this.f178394u = json.optInt("cheekBone");
        this.f178395v = json.optInt("lowerJawbone");
        this.f178396w = json.optInt("wingOfNose");
        this.f178397x = json.optInt("chinShort");
        this.f178398y = json.optInt("chinLong");
        this.f178399z = json.optInt("hairLineHigh");
        this.A = json.optInt("hairLineLow");
        this.B = json.optInt("bigEye");
        this.C = json.optInt("boySlim");
        this.D = json.optInt("girlSlim");
        this.E = json.optInt("mouthMorph");
        this.F = json.optInt("zhaiLian");
        this.G = json.optInt("contour");
        this.H = json.optInt("filterRate");
    }

    public final String a() {
        return b0.b("\n               enableBeautify:" + this.f178381e + "\n               enableFilter:" + this.f178382f + "\n               skinSmooth:" + this.f178383g + "\n               eyeMorph:" + this.f178384h + "\n               faceMorph:" + this.f178385i + "\n               skinBright:" + this.f178386m + "\n               eyeBright:" + this.f178387n + "\n               rosy:" + this.f178388o + "\n               eyePouch:" + this.f178389p + "\n               smileFolds:" + this.f178390q + "\n               sharpen" + this.f178391r + "\n               teethBright" + this.f178392s + "\n               smallHead:" + this.f178393t + "\n               cheekBone:" + this.f178394u + "\n               lowerJawbone:" + this.f178395v + "\n               wingOfNose:" + this.f178396w + "\n               chinShort:" + this.f178397x + "\n               hairLineHigh:" + this.f178399z + "\n               hairLineLow:" + this.A + "\n               bigEye:" + this.B + "\n               boySlim:" + this.C + "\n               girlSlim:" + this.D + "\n               mouthMorph:" + this.E + "\n               zhaiLian:" + this.F + "\n               contour:" + this.G + "\n               filterRate:" + this.H + "\n               ");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f178380d);
        dest.writeByte(this.f178381e ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f178382f ? (byte) 1 : (byte) 0);
        dest.writeInt(this.f178383g);
        dest.writeInt(this.f178384h);
        dest.writeInt(this.f178385i);
        dest.writeInt(this.f178386m);
        dest.writeInt(this.f178387n);
        dest.writeInt(this.f178388o);
        dest.writeInt(this.f178389p);
        dest.writeInt(this.f178390q);
        dest.writeInt(this.f178391r);
        dest.writeInt(this.f178392s);
        dest.writeInt(this.f178393t);
        dest.writeInt(this.f178394u);
        dest.writeInt(this.f178395v);
        dest.writeInt(this.f178396w);
        dest.writeInt(this.f178397x);
        dest.writeInt(this.f178398y);
        dest.writeInt(this.f178399z);
        dest.writeInt(this.A);
        dest.writeInt(this.B);
        dest.writeInt(this.C);
        dest.writeInt(this.D);
        dest.writeInt(this.E);
        dest.writeInt(this.H);
        dest.writeString(this.I);
    }

    public XEffectConfig(Parcel in6) {
        o.g(in6, "in");
        this.f178380d = in6.readInt();
        this.f178381e = in6.readByte() != 0;
        this.f178382f = in6.readByte() != 0;
        this.f178383g = in6.readInt();
        this.f178384h = in6.readInt();
        this.f178385i = in6.readInt();
        this.f178386m = in6.readInt();
        this.f178387n = in6.readInt();
        this.f178388o = in6.readInt();
        this.f178389p = in6.readInt();
        this.f178390q = in6.readInt();
        this.f178391r = in6.readInt();
        this.f178392s = in6.readInt();
        this.f178393t = in6.readInt();
        this.f178394u = in6.readInt();
        this.f178395v = in6.readInt();
        this.f178396w = in6.readInt();
        this.f178397x = in6.readInt();
        this.f178398y = in6.readInt();
        this.f178399z = in6.readInt();
        this.A = in6.readInt();
        this.B = in6.readInt();
        this.C = in6.readInt();
        this.D = in6.readInt();
        this.E = in6.readInt();
        this.H = in6.readInt();
        this.I = in6.readString();
    }
}
