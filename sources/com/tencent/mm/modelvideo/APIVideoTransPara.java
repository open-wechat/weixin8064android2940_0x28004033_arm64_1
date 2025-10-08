package com.tencent.mm.modelvideo;

import android.os.Parcel;
import android.os.Parcelable;
import aw0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/modelvideo/APIVideoTransPara;", "Landroid/os/Parcelable;", "", "CREATOR", "aw0/a", "video-logic-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class APIVideoTransPara implements Parcelable, Cloneable {
    public static final a CREATOR = new a(null);
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f67500J;
    public int K;

    /* renamed from: d, reason: collision with root package name */
    public int f67501d;

    /* renamed from: e, reason: collision with root package name */
    public int f67502e;

    /* renamed from: f, reason: collision with root package name */
    public int f67503f;

    /* renamed from: g, reason: collision with root package name */
    public int f67504g;

    /* renamed from: h, reason: collision with root package name */
    public int f67505h;

    /* renamed from: i, reason: collision with root package name */
    public int f67506i;

    /* renamed from: m, reason: collision with root package name */
    public int f67507m;

    /* renamed from: n, reason: collision with root package name */
    public int f67508n;

    /* renamed from: o, reason: collision with root package name */
    public int f67509o;

    /* renamed from: p, reason: collision with root package name */
    public int f67510p;

    /* renamed from: q, reason: collision with root package name */
    public int f67511q;

    /* renamed from: r, reason: collision with root package name */
    public int f67512r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f67513s;

    /* renamed from: t, reason: collision with root package name */
    public int f67514t;

    /* renamed from: u, reason: collision with root package name */
    public int f67515u;

    /* renamed from: v, reason: collision with root package name */
    public int f67516v;

    /* renamed from: w, reason: collision with root package name */
    public float f67517w;

    /* renamed from: x, reason: collision with root package name */
    public float f67518x;

    /* renamed from: y, reason: collision with root package name */
    public int f67519y;

    /* renamed from: z, reason: collision with root package name */
    public int f67520z;

    public APIVideoTransPara() {
        this.f67510p = 1;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[isDefault " + this.f67513s + " width " + this.f67501d + " height " + this.f67502e + " fps " + this.f67503f + " video bitrate " + this.f67504g + " iFrame " + this.f67507m + " audio bitrate " + this.f67508n + " audioSampleRate " + this.f67509o + "audioChannelCount " + this.f67510p + " duration " + this.f67505h + " profile index " + this.f67511q + " preset index " + this.f67512r + " thumbSize " + this.f67514t + " abaSwitch " + this.f67515u + " qpSwitch " + this.f67516v + " swHevcRatio " + this.f67517w + " hwHevcRatio " + this.f67518x + " ceilingVideoBR " + this.f67519y + " flooringVideoBR " + this.f67520z + " isEnableHEVCEncode " + this.A + " isEnable1080p " + this.B + " maxVideoSize " + this.C + " minQP " + this.D + " maxQP " + this.E + " takePhotosVideoBR " + this.F + " remuxScene " + this.G + " enableHdrTransCode " + this.H + " hdrType " + this.I + " hwEnableHevc " + this.f67500J + " swEnableHevc " + this.K + ']';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f67501d);
        dest.writeInt(this.f67502e);
        dest.writeInt(this.f67503f);
        dest.writeInt(this.f67504g);
        dest.writeInt(this.f67505h);
        dest.writeInt(this.f67507m);
        dest.writeInt(this.f67508n);
        dest.writeInt(this.f67509o);
        dest.writeInt(this.f67511q);
        dest.writeInt(this.f67512r);
        dest.writeInt(this.f67513s ? 1 : 0);
        dest.writeInt(this.f67514t);
        dest.writeInt(this.f67515u);
        dest.writeInt(this.f67516v);
        dest.writeFloat(this.f67517w);
        dest.writeFloat(this.f67518x);
        dest.writeInt(this.f67519y);
        dest.writeInt(this.f67520z);
        dest.writeInt(this.A);
        dest.writeInt(this.B);
        dest.writeInt(this.C);
        dest.writeInt(this.D);
        dest.writeInt(this.E);
        dest.writeInt(this.F);
        dest.writeInt(this.G);
        dest.writeInt(this.H ? 1 : 0);
        dest.writeInt(this.I);
        dest.writeInt(this.f67510p);
        dest.writeInt(this.f67500J);
        dest.writeInt(this.K);
        dest.writeInt(this.f67506i);
    }

    public APIVideoTransPara(Parcel in6) {
        o.g(in6, "in");
        this.f67510p = 1;
        this.f67501d = in6.readInt();
        this.f67502e = in6.readInt();
        this.f67503f = in6.readInt();
        this.f67504g = in6.readInt();
        this.f67505h = in6.readInt();
        this.f67507m = in6.readInt();
        this.f67508n = in6.readInt();
        this.f67509o = in6.readInt();
        this.f67511q = in6.readInt();
        this.f67512r = in6.readInt();
        this.f67513s = in6.readInt() > 0;
        this.f67514t = in6.readInt();
        this.f67515u = in6.readInt();
        this.f67516v = in6.readInt();
        this.f67517w = in6.readFloat();
        this.f67518x = in6.readFloat();
        this.f67519y = in6.readInt();
        this.f67520z = in6.readInt();
        this.A = in6.readInt();
        this.B = in6.readInt();
        this.C = in6.readInt();
        this.D = in6.readInt();
        this.E = in6.readInt();
        this.F = in6.readInt();
        this.G = in6.readInt();
        this.H = in6.readInt() > 0;
        this.I = in6.readInt();
        this.f67510p = in6.readInt();
        this.f67500J = in6.readInt();
        this.K = in6.readInt();
        this.f67506i = in6.readInt();
    }
}
