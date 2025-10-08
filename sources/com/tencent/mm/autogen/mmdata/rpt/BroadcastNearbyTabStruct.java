package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class BroadcastNearbyTabStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f52751g;

    /* renamed from: h, reason: collision with root package name */
    public long f52752h;

    /* renamed from: j, reason: collision with root package name */
    public long f52754j;

    /* renamed from: k, reason: collision with root package name */
    public long f52755k;

    /* renamed from: l, reason: collision with root package name */
    public long f52756l;

    /* renamed from: m, reason: collision with root package name */
    public long f52757m;

    /* renamed from: q, reason: collision with root package name */
    public long f52761q;

    /* renamed from: r, reason: collision with root package name */
    public long f52762r;

    /* renamed from: s, reason: collision with root package name */
    public long f52763s;

    /* renamed from: t, reason: collision with root package name */
    public long f52764t;

    /* renamed from: u, reason: collision with root package name */
    public long f52765u;

    /* renamed from: v, reason: collision with root package name */
    public long f52766v;

    /* renamed from: d, reason: collision with root package name */
    public String f52748d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52749e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f52750f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52753i = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52758n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52759o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f52760p = "";

    @Override // ql3.a
    public int g() {
        return 21855;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52748d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52749e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52750f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52751g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52752h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52753i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52754j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52755k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52756l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52757m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52758n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52759o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52760p);
        stringBuffer.append(",");
        stringBuffer.append(this.f52761q);
        stringBuffer.append(",");
        stringBuffer.append(this.f52762r);
        stringBuffer.append(",");
        stringBuffer.append(this.f52763s);
        stringBuffer.append(",");
        stringBuffer.append(this.f52764t);
        stringBuffer.append(",");
        stringBuffer.append(this.f52765u);
        stringBuffer.append(",");
        stringBuffer.append(this.f52766v);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f52748d);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f52749e);
        stringBuffer.append("\r\nclickTabContextid:");
        stringBuffer.append(this.f52750f);
        stringBuffer.append("\r\nnearby_uin:");
        stringBuffer.append(this.f52751g);
        stringBuffer.append("\r\ndistance:");
        stringBuffer.append(this.f52752h);
        stringBuffer.append("\r\ndistrict:");
        stringBuffer.append(this.f52753i);
        stringBuffer.append("\r\nif_sns:");
        stringBuffer.append(this.f52754j);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f52755k);
        stringBuffer.append("\r\nactionTS:");
        stringBuffer.append(this.f52756l);
        stringBuffer.append("\r\nfilterType:");
        stringBuffer.append(this.f52757m);
        stringBuffer.append("\r\nnearby_username:");
        stringBuffer.append(this.f52758n);
        stringBuffer.append("\r\ncity:");
        stringBuffer.append(this.f52759o);
        stringBuffer.append("\r\ncountry:");
        stringBuffer.append(this.f52760p);
        stringBuffer.append("\r\nif_finder:");
        stringBuffer.append(this.f52761q);
        stringBuffer.append("\r\nif_signature:");
        stringBuffer.append(this.f52762r);
        stringBuffer.append("\r\nif_nickname_has_emoji:");
        stringBuffer.append(this.f52763s);
        stringBuffer.append("\r\nto_user_pos:");
        stringBuffer.append(this.f52764t);
        stringBuffer.append("\r\nto_user_gender:");
        stringBuffer.append(this.f52765u);
        stringBuffer.append("\r\nstaytime:");
        stringBuffer.append(this.f52766v);
        return stringBuffer.toString();
    }
}
