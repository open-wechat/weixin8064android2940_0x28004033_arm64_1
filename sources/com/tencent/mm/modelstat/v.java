package com.tencent.mm.modelstat;

import android.database.Cursor;

/* loaded from: classes10.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public int f67434a = -2;

    /* renamed from: b, reason: collision with root package name */
    public int f67435b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f67436c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f67437d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f67438e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f67439f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f67440g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f67441h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f67442i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f67443j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f67444k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f67445l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f67446m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f67447n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f67448o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f67449p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f67450q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f67451r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f67452s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f67453t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f67454u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f67455v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f67456w = 0;

    /* renamed from: x, reason: collision with root package name */
    public long f67457x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f67458y = 0;

    /* renamed from: z, reason: collision with root package name */
    public long f67459z = 0;
    public long A = 0;
    public long B = 0;
    public long C = 0;
    public long D = 0;
    public long E = 0;

    public void a(Cursor cursor) {
        this.f67435b = cursor.getInt(0);
        this.f67436c = cursor.getInt(1);
        this.f67437d = cursor.getInt(2);
        this.f67438e = cursor.getLong(3);
        this.f67439f = cursor.getInt(4);
        this.f67440g = cursor.getLong(5);
        this.f67441h = cursor.getInt(6);
        this.f67442i = cursor.getLong(7);
        this.f67443j = cursor.getInt(8);
        this.f67444k = cursor.getLong(9);
        this.f67445l = cursor.getLong(10);
        this.f67446m = cursor.getLong(11);
        this.f67447n = cursor.getLong(12);
        this.f67448o = cursor.getLong(13);
        this.f67449p = cursor.getInt(14);
        this.f67450q = cursor.getLong(15);
        this.f67451r = cursor.getInt(16);
        this.f67452s = cursor.getLong(17);
        this.f67453t = cursor.getInt(18);
        this.f67454u = cursor.getLong(19);
        this.f67455v = cursor.getInt(20);
        this.f67456w = cursor.getLong(21);
        this.f67457x = cursor.getLong(22);
        this.f67458y = cursor.getLong(23);
        this.f67459z = cursor.getLong(24);
        this.A = cursor.getLong(25);
        this.B = cursor.getLong(26);
        this.C = cursor.getLong(27);
        this.D = cursor.getLong(28);
        this.E = cursor.getLong(29);
    }

    public String toString() {
        return String.format("NetStatInfo:[mobile in=%dB/%dB/%dB, out=%dB/%dB/%dB][wifi in=%dB/%dB/%dB, out=%dB/%dB/%dB][text in=%d/%dB, out=%d/%dB][image in=%d/%dB, out=%d/%dB][voice in=%d/%dB, out=%d/%dB][video in=%d/%dB, out=%d/%dB]", Long.valueOf(this.f67445l), Long.valueOf(this.B), Long.valueOf(this.f67447n), Long.valueOf(this.f67457x), Long.valueOf(this.D), Long.valueOf(this.f67459z), Long.valueOf(this.f67446m), Long.valueOf(this.C), Long.valueOf(this.f67448o), Long.valueOf(this.f67458y), Long.valueOf(this.E), Long.valueOf(this.A), Integer.valueOf(this.f67437d), Long.valueOf(this.f67438e), Integer.valueOf(this.f67449p), Long.valueOf(this.f67450q), Integer.valueOf(this.f67439f), Long.valueOf(this.f67440g), Integer.valueOf(this.f67451r), Long.valueOf(this.f67452s), Integer.valueOf(this.f67441h), Long.valueOf(this.f67442i), Integer.valueOf(this.f67453t), Long.valueOf(this.f67454u), Integer.valueOf(this.f67443j), Long.valueOf(this.f67444k), Integer.valueOf(this.f67455v), Long.valueOf(this.f67456w));
    }
}
