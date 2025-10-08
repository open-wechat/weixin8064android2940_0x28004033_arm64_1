package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderFeedTimelineStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f54001d;

    /* renamed from: g, reason: collision with root package name */
    public long f54004g;

    /* renamed from: h, reason: collision with root package name */
    public long f54005h;

    /* renamed from: i, reason: collision with root package name */
    public long f54006i;

    /* renamed from: k, reason: collision with root package name */
    public int f54008k;

    /* renamed from: l, reason: collision with root package name */
    public int f54009l;

    /* renamed from: m, reason: collision with root package name */
    public int f54010m;

    /* renamed from: n, reason: collision with root package name */
    public int f54011n;

    /* renamed from: e, reason: collision with root package name */
    public String f54002e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54003f = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54007j = "";

    /* renamed from: o, reason: collision with root package name */
    public final String f54012o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f54013p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f54014q = "";

    @Override // ql3.a
    public int g() {
        return 18260;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54001d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54002e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54003f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54004g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54005h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54006i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54007j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54008k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54009l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54010m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54011n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54012o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54013p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54014q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PID:");
        stringBuffer.append(this.f54001d);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f54002e);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f54003f);
        stringBuffer.append("\r\nfrontTime:");
        stringBuffer.append(this.f54004g);
        stringBuffer.append("\r\nstayTotalTime:");
        stringBuffer.append(this.f54005h);
        stringBuffer.append("\r\nscrollTotalTime:");
        stringBuffer.append(this.f54006i);
        stringBuffer.append("\r\nreportFeedList:");
        stringBuffer.append(this.f54007j);
        stringBuffer.append("\r\nreportFeedCount:");
        stringBuffer.append(this.f54008k);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f54009l);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f54010m);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f54011n);
        stringBuffer.append("\r\nPerformance:");
        stringBuffer.append(this.f54012o);
        stringBuffer.append("\r\nSessionPageId:");
        stringBuffer.append(this.f54013p);
        stringBuffer.append("\r\nSessionKey:");
        stringBuffer.append(this.f54014q);
        return stringBuffer.toString();
    }
}
