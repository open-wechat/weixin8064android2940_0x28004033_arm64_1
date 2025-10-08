package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderSearchClickStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54945f;

    /* renamed from: g, reason: collision with root package name */
    public int f54946g;

    /* renamed from: i, reason: collision with root package name */
    public int f54948i;

    /* renamed from: j, reason: collision with root package name */
    public int f54949j;

    /* renamed from: k, reason: collision with root package name */
    public int f54950k;

    /* renamed from: n, reason: collision with root package name */
    public int f54953n;

    /* renamed from: p, reason: collision with root package name */
    public int f54955p;

    /* renamed from: q, reason: collision with root package name */
    public int f54956q;

    /* renamed from: d, reason: collision with root package name */
    public String f54943d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54944e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54947h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54951l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54952m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54954o = "";

    @Override // ql3.a
    public int g() {
        return 18690;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54943d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54944e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54945f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54946g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54947h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54948i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54949j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54950k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54951l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54952m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54953n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54954o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54955p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54956q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RequestId:");
        stringBuffer.append(this.f54943d);
        stringBuffer.append("\r\nQuery:");
        stringBuffer.append(this.f54944e);
        stringBuffer.append("\r\nRequestType:");
        stringBuffer.append(this.f54945f);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f54946g);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f54947h);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f54948i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f54949j);
        stringBuffer.append("\r\nmyAccountType:");
        stringBuffer.append(this.f54950k);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f54951l);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f54952m);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f54953n);
        stringBuffer.append("\r\nsearchSessionid:");
        stringBuffer.append(this.f54954o);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f54955p);
        stringBuffer.append("\r\nsearchType:");
        stringBuffer.append(this.f54956q);
        return stringBuffer.toString();
    }
}
