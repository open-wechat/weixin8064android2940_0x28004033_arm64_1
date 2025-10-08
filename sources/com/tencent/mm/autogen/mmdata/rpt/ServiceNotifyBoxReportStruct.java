package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class ServiceNotifyBoxReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57326d;

    /* renamed from: e, reason: collision with root package name */
    public long f57327e;

    /* renamed from: i, reason: collision with root package name */
    public long f57331i;

    /* renamed from: j, reason: collision with root package name */
    public long f57332j;

    /* renamed from: k, reason: collision with root package name */
    public long f57333k;

    /* renamed from: l, reason: collision with root package name */
    public long f57334l;

    /* renamed from: m, reason: collision with root package name */
    public long f57335m;

    /* renamed from: n, reason: collision with root package name */
    public long f57336n;

    /* renamed from: o, reason: collision with root package name */
    public long f57337o;

    /* renamed from: p, reason: collision with root package name */
    public long f57338p;

    /* renamed from: f, reason: collision with root package name */
    public String f57328f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57329g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57330h = "";

    /* renamed from: q, reason: collision with root package name */
    public String f57339q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f57340r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f57341s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f57342t = "";

    @Override // ql3.a
    public int g() {
        return 32753;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57326d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57327e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57328f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57329g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57330h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57331i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57332j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57333k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57334l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57335m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57336n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57337o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57338p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57339q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57340r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57341s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57342t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpType:");
        stringBuffer.append(this.f57326d);
        stringBuffer.append("\r\nOpTimestamp:");
        stringBuffer.append(this.f57327e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57328f);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f57329g);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f57330h);
        stringBuffer.append("\r\nNoticeTimestamp:");
        stringBuffer.append(this.f57331i);
        stringBuffer.append("\r\nInboxIndex:");
        stringBuffer.append(this.f57332j);
        stringBuffer.append("\r\nIsMuted:");
        stringBuffer.append(this.f57333k);
        stringBuffer.append("\r\nFirstExpose:");
        stringBuffer.append(this.f57334l);
        stringBuffer.append("\r\nNoticeType:");
        stringBuffer.append(this.f57335m);
        stringBuffer.append("\r\nIsRed:");
        stringBuffer.append(this.f57336n);
        stringBuffer.append("\r\nRedCount:");
        stringBuffer.append(this.f57337o);
        stringBuffer.append("\r\nAccountType:");
        stringBuffer.append(this.f57338p);
        stringBuffer.append("\r\nTemplatelD:");
        stringBuffer.append(this.f57339q);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f57340r);
        stringBuffer.append("\r\nfeedId:");
        stringBuffer.append(this.f57341s);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f57342t);
        return stringBuffer.toString();
    }
}
