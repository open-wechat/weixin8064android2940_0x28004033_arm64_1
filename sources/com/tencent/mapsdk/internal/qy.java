package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;

/* loaded from: classes11.dex */
public final class qy {

    /* renamed from: a, reason: collision with root package name */
    public static final int f32534a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final int f32535b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static final int f32536c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static final int f32537d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f32538e = 16;

    /* renamed from: f, reason: collision with root package name */
    public static final int f32539f = 256;

    /* renamed from: g, reason: collision with root package name */
    public static final int f32540g = 4096;

    /* renamed from: h, reason: collision with root package name */
    public static final int f32541h = 65536;
    private Rect B;

    /* renamed from: i, reason: collision with root package name */
    public GeoPoint f32542i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap[] f32543j;

    /* renamed from: o, reason: collision with root package name */
    public int f32548o;

    /* renamed from: p, reason: collision with root package name */
    boolean f32549p;

    /* renamed from: q, reason: collision with root package name */
    public int f32550q;

    /* renamed from: r, reason: collision with root package name */
    public int f32551r;

    /* renamed from: s, reason: collision with root package name */
    public int f32552s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f32554u;

    /* renamed from: w, reason: collision with root package name */
    protected String f32556w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f32557x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f32558y;

    /* renamed from: k, reason: collision with root package name */
    public float f32544k = 0.5f;

    /* renamed from: l, reason: collision with root package name */
    public float f32545l = 0.5f;

    /* renamed from: m, reason: collision with root package name */
    public float f32546m = 1.0f;

    /* renamed from: n, reason: collision with root package name */
    public boolean f32547n = false;

    /* renamed from: t, reason: collision with root package name */
    public int f32553t = 2;

    /* renamed from: v, reason: collision with root package name */
    public boolean f32555v = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f32559z = true;
    public Object A = "";

    private qy a(GeoPoint geoPoint) {
        this.f32542i = geoPoint;
        return this;
    }

    private GeoPoint b() {
        return this.f32542i;
    }

    private Rect c() {
        return this.B;
    }

    private Bitmap[] d() {
        return this.f32543j;
    }

    private boolean e() {
        return this.f32547n;
    }

    private float f() {
        return this.f32546m;
    }

    private int[] g() {
        float f16 = this.f32544k;
        int i16 = 1;
        int i17 = f16 == 0.0f ? 4096 : f16 == 1.0f ? 65536 : 1;
        float f17 = this.f32545l;
        if (f17 == 0.0f) {
            i16 = 256;
        } else if (f17 == 1.0f) {
            i16 = 16;
        }
        return new int[]{i17 | i16};
    }

    private int h() {
        float f16 = this.f32544k;
        int i16 = 1;
        int i17 = f16 == 0.0f ? 4096 : f16 == 1.0f ? 65536 : 1;
        float f17 = this.f32545l;
        if (f17 == 0.0f) {
            i16 = 256;
        } else if (f17 == 1.0f) {
            i16 = 16;
        }
        return new int[]{i17 | i16}[0];
    }

    private float i() {
        return this.f32544k;
    }

    private float j() {
        return this.f32545l;
    }

    private int k() {
        return this.f32548o;
    }

    private boolean l() {
        return this.f32549p;
    }

    private boolean m() {
        return this.f32557x;
    }

    private boolean n() {
        return this.f32558y;
    }

    private int o() {
        return this.f32550q;
    }

    private int p() {
        return this.f32551r;
    }

    private int q() {
        return this.f32552s;
    }

    private int r() {
        return this.f32553t;
    }

    private boolean s() {
        return this.f32554u;
    }

    private boolean t() {
        return this.f32555v;
    }

    private boolean u() {
        return this.f32559z;
    }

    private Object v() {
        return this.A;
    }

    private String w() {
        Object obj = this.A;
        return obj == null ? "" : obj.toString();
    }

    private qy b(boolean z16) {
        this.f32547n = z16;
        return this;
    }

    private qy c(boolean z16) {
        this.f32549p = z16;
        return this;
    }

    private qy d(boolean z16) {
        this.f32557x = z16;
        return this;
    }

    private qy e(boolean z16) {
        this.f32558y = z16;
        return this;
    }

    private qy f(boolean z16) {
        this.f32554u = z16;
        return this;
    }

    public final qy a(String str, Bitmap... bitmapArr) {
        this.f32556w = str;
        this.f32543j = bitmapArr;
        return this;
    }

    private qy b(int i16) {
        this.f32552s = i16;
        return this;
    }

    private qy c(int i16) {
        this.f32553t = i16;
        return this;
    }

    private qy a(int i16, int i17) {
        this.f32550q = i16;
        this.f32551r = i17;
        return this;
    }

    private qy g(boolean z16) {
        this.f32559z = z16;
        return this;
    }

    private qy a(boolean z16) {
        this.f32555v = z16;
        return this;
    }

    private qy a(int i16, int i17, int i18, int i19) {
        this.B = new Rect(i16, i17, i18, i19);
        return this;
    }

    public final String a() {
        return this.f32556w;
    }

    private qy a(float f16) {
        this.f32546m = f16;
        return this;
    }

    private qy a(int... iArr) {
        if (iArr == null) {
            this.f32544k = 0.5f;
            this.f32545l = 1.0f;
            return this;
        }
        this.f32544k = 0.5f;
        this.f32545l = 0.5f;
        if (iArr.length != 1) {
            return this;
        }
        int i16 = iArr[0];
        if ((i16 & 256) == 256) {
            this.f32545l = 0.0f;
        } else if ((i16 & 16) == 16) {
            this.f32545l = 1.0f;
        }
        if ((i16 & 4096) == 4096) {
            this.f32544k = 0.0f;
        } else if ((i16 & 65536) == 65536) {
            this.f32544k = 1.0f;
        }
        return this;
    }

    public final qy a(float f16, float f17) {
        this.f32544k = f16;
        this.f32545l = f17;
        return this;
    }

    private qy a(int i16) {
        this.f32548o = i16;
        return this;
    }

    private qy a(Object obj) {
        this.A = obj;
        return this;
    }
}
