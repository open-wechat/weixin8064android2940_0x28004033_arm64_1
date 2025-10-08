package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hg extends hh {

    /* renamed from: a */
    @Json(name = "create")
    public long f31182a;

    /* renamed from: b */
    @Json(name = "destroy")
    public long f31183b;

    /* renamed from: c */
    @Json(name = "tag")
    public String f31184c;

    /* renamed from: d */
    @Json(name = "mapLoad")
    private hb f31185d;

    /* renamed from: e */
    @Json(name = "oversea")
    private hd f31186e;

    /* renamed from: f */
    @Json(name = "indoorLog")
    private ha f31187f;

    /* renamed from: h */
    @Json(name = "darkMode")
    private gv f31188h;

    /* renamed from: i */
    @Json(name = "pointEvent")
    private he f31189i;

    /* renamed from: j */
    @Json(name = "aoi")
    private gq f31190j;

    /* renamed from: k */
    @Json(name = "vectorHeat")
    private hk f31191k;

    /* renamed from: l */
    @Json(name = "heatMap")
    private gz f31192l;

    /* renamed from: m */
    @Json(name = "arcLine")
    private gr f31193m;

    /* renamed from: n */
    @Json(name = "dotScatter")
    private gw f31194n;

    /* renamed from: o */
    @Json(name = "bitmapScatter")
    private gt f31195o;

    /* renamed from: p */
    @Json(name = "trail")
    private hi f31196p;

    /* renamed from: q */
    @Json(name = "model")
    private gx f31197q;

    /* renamed from: r */
    @Json(name = "groundOverlay")
    private gy f31198r;

    /* renamed from: s */
    @Json(name = "offline")
    private hc f31199s;

    /* renamed from: t */
    @Json(name = "customStyle")
    private gu f31200t;

    /* renamed from: u */
    @Json(name = "ugc")
    private hj f31201u;

    /* renamed from: v */
    @Json(name = "promote")
    private hf f31202v;

    /* renamed from: w */
    @Json(name = "auth")
    private gs f31203w;

    public hg() {
    }

    private void a(String str) {
        this.f31184c = str;
    }

    private hg u() {
        this.f31183b = System.currentTimeMillis() - this.f31182a;
        return this;
    }

    public final hd b() {
        if (this.f31186e == null) {
            this.f31186e = new hd(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31186e;
    }

    public final hj c() {
        if (this.f31201u == null) {
            this.f31201u = new hj(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31201u;
    }

    public final ha d() {
        if (this.f31187f == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f31204g;
            this.f31187f = new ha(jCurrentTimeMillis - j16, j16);
        }
        return this.f31187f;
    }

    public final gv e() {
        if (this.f31188h == null) {
            this.f31188h = new gv(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31188h;
    }

    public final he f() {
        if (this.f31189i == null) {
            this.f31189i = new he(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31189i;
    }

    public final gq g() {
        if (this.f31190j == null) {
            this.f31190j = new gq(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31190j;
    }

    public final hk h() {
        if (this.f31191k == null) {
            this.f31191k = new hk(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31191k;
    }

    public final gz i() {
        if (this.f31192l == null) {
            this.f31192l = new gz(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31192l;
    }

    public final gr j() {
        if (this.f31193m == null) {
            this.f31193m = new gr(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31193m;
    }

    public final gw k() {
        if (this.f31194n == null) {
            this.f31194n = new gw(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31194n;
    }

    public final gt l() {
        if (this.f31195o == null) {
            this.f31195o = new gt(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31195o;
    }

    public final hi m() {
        if (this.f31196p == null) {
            this.f31196p = new hi(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31196p;
    }

    public final gx n() {
        if (this.f31197q == null) {
            this.f31197q = new gx(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31197q;
    }

    public final gy o() {
        if (this.f31198r == null) {
            this.f31198r = new gy(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31198r;
    }

    public final hc p() {
        if (this.f31199s == null) {
            this.f31199s = new hc(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31199s;
    }

    public final gu q() {
        if (this.f31200t == null) {
            this.f31200t = new gu(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31200t;
    }

    public final hf r() {
        if (this.f31202v == null) {
            this.f31202v = new hf(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31202v;
    }

    public final gs s() {
        if (this.f31203w == null) {
            this.f31203w = new gs(System.currentTimeMillis() - this.f31204g);
        }
        return this.f31203w;
    }

    public hg(long j16) {
        super(j16);
        this.f31182a = j16;
    }

    public final hb a() {
        if (this.f31185d == null) {
            this.f31185d = new hb(this.f31204g);
        }
        return this.f31185d;
    }
}
