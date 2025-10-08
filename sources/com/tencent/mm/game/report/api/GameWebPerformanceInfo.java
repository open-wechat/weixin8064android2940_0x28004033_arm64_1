package com.tencent.mm.game.report.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import td0.c;

/* loaded from: classes6.dex */
public class GameWebPerformanceInfo implements Parcelable {
    public static final Parcelable.Creator<GameWebPerformanceInfo> CREATOR = new c();
    public static final Map Q = new HashMap();
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f64175J;
    public final long K;
    public final long L;
    public String M;
    public String N;
    public String P;

    /* renamed from: d, reason: collision with root package name */
    public String f64176d;

    /* renamed from: e, reason: collision with root package name */
    public String f64177e;

    /* renamed from: f, reason: collision with root package name */
    public int f64178f;

    /* renamed from: g, reason: collision with root package name */
    public int f64179g;

    /* renamed from: h, reason: collision with root package name */
    public int f64180h;

    /* renamed from: i, reason: collision with root package name */
    public int f64181i;

    /* renamed from: m, reason: collision with root package name */
    public final int f64182m;

    /* renamed from: n, reason: collision with root package name */
    public final int f64183n;

    /* renamed from: o, reason: collision with root package name */
    public int f64184o;

    /* renamed from: p, reason: collision with root package name */
    public int f64185p;

    /* renamed from: q, reason: collision with root package name */
    public String f64186q;

    /* renamed from: r, reason: collision with root package name */
    public long f64187r;

    /* renamed from: s, reason: collision with root package name */
    public long f64188s;

    /* renamed from: t, reason: collision with root package name */
    public long f64189t;

    /* renamed from: u, reason: collision with root package name */
    public long f64190u;

    /* renamed from: v, reason: collision with root package name */
    public long f64191v;

    /* renamed from: w, reason: collision with root package name */
    public long f64192w;

    /* renamed from: x, reason: collision with root package name */
    public long f64193x;

    /* renamed from: y, reason: collision with root package name */
    public long f64194y;

    /* renamed from: z, reason: collision with root package name */
    public long f64195z;

    public GameWebPerformanceInfo(Parcel parcel, c cVar) {
        this.f64176d = parcel.readString();
        this.f64177e = parcel.readString();
        this.f64178f = parcel.readInt();
        this.f64179g = parcel.readInt();
        this.f64180h = parcel.readInt();
        this.f64181i = parcel.readInt();
        this.f64182m = parcel.readInt();
        this.f64183n = parcel.readInt();
        this.f64184o = parcel.readInt();
        this.f64185p = parcel.readInt();
        this.f64186q = parcel.readString();
        this.f64187r = parcel.readLong();
        this.f64188s = parcel.readLong();
        this.f64189t = parcel.readLong();
        this.f64190u = parcel.readLong();
        this.f64191v = parcel.readLong();
        this.f64192w = parcel.readLong();
        this.f64193x = parcel.readLong();
        this.f64194y = parcel.readLong();
        this.f64195z = parcel.readLong();
        this.A = parcel.readLong();
        this.B = parcel.readLong();
        this.C = parcel.readLong();
        this.D = parcel.readLong();
        this.E = parcel.readLong();
        this.F = parcel.readLong();
        this.G = parcel.readLong();
        this.H = parcel.readLong();
        this.I = parcel.readLong();
        this.f64175J = parcel.readLong();
        this.K = parcel.readLong();
        this.L = parcel.readLong();
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.P = parcel.readString();
    }

    public static synchronized GameWebPerformanceInfo a(String str) {
        GameWebPerformanceInfo gameWebPerformanceInfo;
        Map map = Q;
        if (((HashMap) map).containsKey(str)) {
            ((HashMap) map).remove(str);
        }
        gameWebPerformanceInfo = new GameWebPerformanceInfo();
        ((HashMap) map).put(str, gameWebPerformanceInfo);
        return gameWebPerformanceInfo;
    }

    public static synchronized GameWebPerformanceInfo b(String str) {
        if (x8.K0(str)) {
            return new GameWebPerformanceInfo();
        }
        Map map = Q;
        if (((HashMap) map).containsKey(str)) {
            return (GameWebPerformanceInfo) ((HashMap) map).get(str);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = new GameWebPerformanceInfo();
        ((HashMap) map).put(str, gameWebPerformanceInfo);
        return gameWebPerformanceInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("url: %s, isLuggage: %d, isWePkg: %d, isPreloadWebCore: %d, isFirstPage: %d, usedCacheUinKey: %d, jsapiCanUsed: %d, hasFloatLayer: %d, pkgId: %s,startTime: %d, gameCenterUICreate: %d, startWebUI: %d, preloadWePkgBgn: %d,preloadWePkgEnd: %d, preloadWebCoreBgn: %d, preloadWebCoreEnd: %d, webUICreate: %d, webUIOnShowBgn: %d, createViewBgn: %d,createViewEnd: %d, jsbridgeInject: %d, loadUrlBgn: %d, onPageStarted: %d,onPageFinished: %d, getA8keyBgn: %d, getA8keyEnd: %d, webUIInFront: %d, webUIDestroy: %d, commJsVersion: %s, pkgVersion: %s, jsBridgeErrMsg: %s", this.f64176d, Integer.valueOf(this.f64178f), Integer.valueOf(this.f64179g), Integer.valueOf(this.f64180h), Integer.valueOf(this.f64181i), Integer.valueOf(this.f64182m), Integer.valueOf(this.f64184o), Integer.valueOf(this.f64185p), this.f64186q, Long.valueOf(this.f64187r), Long.valueOf(this.f64188s), Long.valueOf(this.f64189t), Long.valueOf(this.f64192w), Long.valueOf(this.f64191v), Long.valueOf(this.f64192w), Long.valueOf(this.f64193x), Long.valueOf(this.f64194y), Long.valueOf(this.f64195z), Long.valueOf(this.A), Long.valueOf(this.B), Long.valueOf(this.C), Long.valueOf(this.D), Long.valueOf(this.E), Long.valueOf(this.F), Long.valueOf(this.G), Long.valueOf(this.H), Long.valueOf(this.I), Long.valueOf(this.f64175J), this.M, this.N, this.P);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f64176d);
        parcel.writeString(this.f64177e);
        parcel.writeInt(this.f64178f);
        parcel.writeInt(this.f64179g);
        parcel.writeInt(this.f64180h);
        parcel.writeInt(this.f64181i);
        parcel.writeInt(this.f64182m);
        parcel.writeInt(this.f64183n);
        parcel.writeInt(this.f64184o);
        parcel.writeInt(this.f64185p);
        parcel.writeString(this.f64186q);
        parcel.writeLong(this.f64187r);
        parcel.writeLong(this.f64188s);
        parcel.writeLong(this.f64189t);
        parcel.writeLong(this.f64190u);
        parcel.writeLong(this.f64191v);
        parcel.writeLong(this.f64192w);
        parcel.writeLong(this.f64193x);
        parcel.writeLong(this.f64194y);
        parcel.writeLong(this.f64195z);
        parcel.writeLong(this.A);
        parcel.writeLong(this.B);
        parcel.writeLong(this.C);
        parcel.writeLong(this.D);
        parcel.writeLong(this.E);
        parcel.writeLong(this.F);
        parcel.writeLong(this.G);
        parcel.writeLong(this.H);
        parcel.writeLong(this.I);
        parcel.writeLong(this.f64175J);
        parcel.writeLong(this.K);
        parcel.writeLong(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeString(this.P);
    }
}
