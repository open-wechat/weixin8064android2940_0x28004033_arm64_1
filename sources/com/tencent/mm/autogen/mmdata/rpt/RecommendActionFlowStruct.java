package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class RecommendActionFlowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56959d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f56960e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f56961f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f56962g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f56963h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f56964i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f56965j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56966k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f56967l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f56968m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f56969n = 0;

    @Override // ql3.a
    public int g() {
        return 30924;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56959d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56960e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56961f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56962g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56963h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56964i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56965j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56966k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56967l);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56968m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56969n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f56959d);
        stringBuffer.append("\r\nactionTime:");
        stringBuffer.append(this.f56960e);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f56961f);
        stringBuffer.append("\r\ncategory:");
        stringBuffer.append(this.f56962g);
        stringBuffer.append("\r\nsearchId:");
        stringBuffer.append(this.f56963h);
        stringBuffer.append("\r\noffset:");
        stringBuffer.append(this.f56964i);
        stringBuffer.append("\r\nrequestId:");
        stringBuffer.append(this.f56965j);
        stringBuffer.append("\r\nnetType:");
        stringBuffer.append(this.f56966k);
        stringBuffer.append("\r\nversion:");
        stringBuffer.append(this.f56967l);
        stringBuffer.append("\r\nisPreload:0\r\nisPrefetch:0\r\nurl:");
        stringBuffer.append(this.f56968m);
        stringBuffer.append("\r\nerrorCode:");
        stringBuffer.append(this.f56969n);
        return stringBuffer.toString();
    }
}
