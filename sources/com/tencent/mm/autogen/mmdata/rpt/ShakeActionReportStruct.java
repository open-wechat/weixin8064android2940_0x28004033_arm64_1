package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class ShakeActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57406d;

    /* renamed from: e, reason: collision with root package name */
    public long f57407e;

    /* renamed from: h, reason: collision with root package name */
    public long f57410h;

    /* renamed from: i, reason: collision with root package name */
    public long f57411i;

    /* renamed from: k, reason: collision with root package name */
    public long f57413k;

    /* renamed from: l, reason: collision with root package name */
    public int f57414l;

    /* renamed from: m, reason: collision with root package name */
    public int f57415m;

    /* renamed from: n, reason: collision with root package name */
    public long f57416n;

    /* renamed from: u, reason: collision with root package name */
    public long f57423u;

    /* renamed from: f, reason: collision with root package name */
    public String f57408f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57409g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57412j = "";

    /* renamed from: o, reason: collision with root package name */
    public String f57417o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f57418p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f57419q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f57420r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f57421s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f57422t = "";

    @Override // ql3.a
    public int g() {
        return 23899;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57406d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57407e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57408f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57409g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57410h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57411i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57412j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57413k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57414l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57415m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57416n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57417o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57418p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57419q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57420r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57421s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57422t);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f57423u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f57406d);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f57407e);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f57408f);
        stringBuffer.append("\r\nToSongOrTv:");
        stringBuffer.append(this.f57409g);
        stringBuffer.append("\r\nToUinPos:");
        stringBuffer.append(this.f57410h);
        stringBuffer.append("\r\nToUinGender:");
        stringBuffer.append(this.f57411i);
        stringBuffer.append("\r\nToUinDistanceStr:");
        stringBuffer.append(this.f57412j);
        stringBuffer.append("\r\nToUinHasSignature:");
        stringBuffer.append(this.f57413k);
        stringBuffer.append("\r\nTabType:");
        stringBuffer.append(this.f57414l);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f57415m);
        stringBuffer.append("\r\nShakeCostTime:");
        stringBuffer.append(this.f57416n);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57417o);
        stringBuffer.append("\r\nSharkSessionID:");
        stringBuffer.append(this.f57418p);
        stringBuffer.append("\r\nToSongName:");
        stringBuffer.append(this.f57419q);
        stringBuffer.append("\r\nToSongSinger:");
        stringBuffer.append(this.f57420r);
        stringBuffer.append("\r\nToSongWeburl:");
        stringBuffer.append(this.f57421s);
        stringBuffer.append("\r\nToSongDataurl:");
        stringBuffer.append(this.f57422t);
        stringBuffer.append("\r\nJumpStatus:0\r\nToSongRecommendPos:0\r\nToSongCopyRighted:");
        stringBuffer.append(this.f57423u);
        return stringBuffer.toString();
    }
}
