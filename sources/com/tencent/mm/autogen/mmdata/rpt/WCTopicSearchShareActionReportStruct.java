package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class WCTopicSearchShareActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59234d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59235e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59236f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f59237g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f59238h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59239i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59240j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59241k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59242l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59243m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59244n;

    /* renamed from: o, reason: collision with root package name */
    public long f59245o;

    @Override // ql3.a
    public int g() {
        return 20997;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59234d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59235e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59236f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59237g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59238h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59239i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59240j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59241k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59242l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59243m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59244n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59245o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f59234d);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f59235e);
        stringBuffer.append("\r\nResultType:");
        stringBuffer.append(this.f59236f);
        stringBuffer.append("\r\nResultQuery:");
        stringBuffer.append(this.f59237g);
        stringBuffer.append("\r\nShareScene:");
        stringBuffer.append(this.f59238h);
        stringBuffer.append("\r\nShareSceneId:");
        stringBuffer.append(this.f59239i);
        stringBuffer.append("\r\nShareSessionId:");
        stringBuffer.append(this.f59240j);
        stringBuffer.append("\r\nShareSearchId:");
        stringBuffer.append(this.f59241k);
        stringBuffer.append("\r\nShareRequestId:");
        stringBuffer.append(this.f59242l);
        stringBuffer.append("\r\nShareDocId:");
        stringBuffer.append(this.f59243m);
        stringBuffer.append("\r\nShareBizType:");
        stringBuffer.append(this.f59244n);
        stringBuffer.append("\r\nShareSubType:");
        stringBuffer.append(this.f59245o);
        return stringBuffer.toString();
    }
}
