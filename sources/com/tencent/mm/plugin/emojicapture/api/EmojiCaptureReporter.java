package com.tencent.mm.plugin.emojicapture.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.report.service.g0;
import su1.a;

/* loaded from: classes10.dex */
public class EmojiCaptureReporter implements Parcelable {
    public static final Parcelable.Creator<EmojiCaptureReporter> CREATOR = new a();
    public String A;
    public int B;
    public int C;
    public String D;
    public int E = 2;
    public int F = 9;
    public int G;

    /* renamed from: d, reason: collision with root package name */
    public long f93041d;

    /* renamed from: e, reason: collision with root package name */
    public long f93042e;

    /* renamed from: f, reason: collision with root package name */
    public long f93043f;

    /* renamed from: g, reason: collision with root package name */
    public long f93044g;

    /* renamed from: h, reason: collision with root package name */
    public final long f93045h;

    /* renamed from: i, reason: collision with root package name */
    public final long f93046i;

    /* renamed from: m, reason: collision with root package name */
    public final long f93047m;

    /* renamed from: n, reason: collision with root package name */
    public long f93048n;

    /* renamed from: o, reason: collision with root package name */
    public long f93049o;

    /* renamed from: p, reason: collision with root package name */
    public long f93050p;

    /* renamed from: q, reason: collision with root package name */
    public String f93051q;

    /* renamed from: r, reason: collision with root package name */
    public int f93052r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f93053s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f93054t;

    /* renamed from: u, reason: collision with root package name */
    public int f93055u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f93056v;

    /* renamed from: w, reason: collision with root package name */
    public final int f93057w;

    /* renamed from: x, reason: collision with root package name */
    public String f93058x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f93059y;

    /* renamed from: z, reason: collision with root package name */
    public String f93060z;

    public EmojiCaptureReporter() {
    }

    public static void b(int i16, long j16, long j17, long j18, long j19, long j26, long j27, int i17, int i18, int i19) {
        g0.INSTANCE.c(15982, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
    }

    public static void c(int i16, int i17) {
        g0.INSTANCE.B(852L, i16, i17);
    }

    public static void d(long j16, int i16, int i17) {
        b(21, j16, 0L, 0L, 0L, 0L, 0L, i16, 0, i17);
        if (i16 == 1) {
            c(5, 1);
            return;
        }
        if (i16 == 3) {
            c(21, 1);
        } else if (i16 == 4) {
            c(29, 1);
        } else {
            if (i16 != 5) {
                return;
            }
            c(30, 1);
        }
    }

    public static void f(long j16, int i16, int i17) {
        b(22, j16, 0L, 0L, 0L, 0L, 0L, 0, i16, i17);
        switch (i16) {
            case 1:
                c(7, 1);
                break;
            case 2:
                c(6, 1);
                break;
            case 3:
                c(8, 1);
                break;
            case 4:
                c(28, 1);
                break;
            case 5:
                c(22, 1);
                break;
            case 6:
                c(24, 1);
                break;
            case 7:
                c(25, 1);
                break;
            case 8:
                c(26, 1);
                break;
            case 9:
                c(27, 1);
                break;
        }
    }

    public void a(String str, String str2) {
        g0.INSTANCE.c(15982, 27, Long.valueOf(this.f93041d), 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(this.G), str, 0, 0, 0, str2, Integer.valueOf(this.E));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e(int i16) {
        g0.INSTANCE.c(15982, Integer.valueOf(i16), Long.valueOf(this.f93041d), 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(this.G), this.A, Integer.valueOf(this.B), 0, Integer.valueOf(this.C), this.D, Integer.valueOf(this.E), Integer.valueOf(this.F));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f93041d);
        parcel.writeLong(this.f93042e);
        parcel.writeLong(this.f93043f);
        parcel.writeLong(this.f93044g);
        parcel.writeLong(this.f93045h);
        parcel.writeLong(this.f93046i);
        parcel.writeLong(this.f93047m);
        parcel.writeLong(this.f93048n);
        parcel.writeLong(this.f93049o);
        parcel.writeLong(this.f93050p);
        parcel.writeInt(this.f93052r);
        parcel.writeByte(this.f93053s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f93054t ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f93055u);
        parcel.writeByte(this.f93056v ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f93057w);
        parcel.writeString(this.f93051q);
        parcel.writeString(this.f93058x);
    }

    public EmojiCaptureReporter(Parcel parcel) {
        this.f93041d = parcel.readLong();
        this.f93042e = parcel.readLong();
        this.f93043f = parcel.readLong();
        this.f93044g = parcel.readLong();
        this.f93045h = parcel.readLong();
        this.f93046i = parcel.readLong();
        this.f93047m = parcel.readLong();
        this.f93048n = parcel.readLong();
        this.f93049o = parcel.readLong();
        this.f93050p = parcel.readLong();
        this.f93052r = parcel.readInt();
        this.f93053s = parcel.readByte() != 0;
        this.f93054t = parcel.readByte() != 0;
        this.f93055u = parcel.readInt();
        this.f93056v = parcel.readByte() != 0;
        this.f93057w = parcel.readInt();
        this.f93051q = parcel.readString();
        this.f93058x = parcel.readString();
    }
}
