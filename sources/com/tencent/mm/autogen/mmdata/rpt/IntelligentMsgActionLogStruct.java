package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class IntelligentMsgActionLogStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f55678f;

    /* renamed from: g, reason: collision with root package name */
    public long f55679g;

    /* renamed from: l, reason: collision with root package name */
    public long f55684l;

    /* renamed from: m, reason: collision with root package name */
    public long f55685m;

    /* renamed from: n, reason: collision with root package name */
    public long f55686n;

    /* renamed from: o, reason: collision with root package name */
    public long f55687o;

    /* renamed from: p, reason: collision with root package name */
    public long f55688p;

    /* renamed from: q, reason: collision with root package name */
    public long f55689q;

    /* renamed from: r, reason: collision with root package name */
    public long f55690r;

    /* renamed from: t, reason: collision with root package name */
    public long f55692t;

    /* renamed from: u, reason: collision with root package name */
    public long f55693u;

    /* renamed from: v, reason: collision with root package name */
    public long f55694v;

    /* renamed from: w, reason: collision with root package name */
    public long f55695w;

    /* renamed from: d, reason: collision with root package name */
    public String f55676d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55677e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55680h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55681i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55682j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f55683k = "";

    /* renamed from: s, reason: collision with root package name */
    public String f55691s = "";

    @Override // ql3.a
    public int g() {
        return 24736;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55676d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55677e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55678f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55679g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55680h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55681i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55682j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55683k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55684l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55685m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55686n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55687o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55688p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55689q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55690r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55691s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55692t);
        stringBuffer.append(",");
        stringBuffer.append(this.f55693u);
        stringBuffer.append(",");
        stringBuffer.append(this.f55694v);
        stringBuffer.append(",");
        stringBuffer.append(this.f55695w);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f55676d);
        stringBuffer.append("\r\nsearchsessionid:");
        stringBuffer.append(this.f55677e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55678f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55679g);
        stringBuffer.append("\r\nPrintQuery:");
        stringBuffer.append(this.f55680h);
        stringBuffer.append("\r\nSearchQuery:");
        stringBuffer.append(this.f55681i);
        stringBuffer.append("\r\nExpoQuery:");
        stringBuffer.append(this.f55682j);
        stringBuffer.append("\r\nKeyword:");
        stringBuffer.append(this.f55683k);
        stringBuffer.append("\r\nSearchScene:");
        stringBuffer.append(this.f55684l);
        stringBuffer.append("\r\nImageCnt:");
        stringBuffer.append(this.f55685m);
        stringBuffer.append("\r\nPeopleCnt:");
        stringBuffer.append(this.f55686n);
        stringBuffer.append("\r\nImageSendTime:");
        stringBuffer.append(this.f55687o);
        stringBuffer.append("\r\nTab:");
        stringBuffer.append(this.f55688p);
        stringBuffer.append("\r\nSearchCost:");
        stringBuffer.append(this.f55689q);
        stringBuffer.append("\r\nIfImageDone:");
        stringBuffer.append(this.f55690r);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f55691s);
        stringBuffer.append("\r\nAllImageCnt:");
        stringBuffer.append(this.f55692t);
        stringBuffer.append("\r\nMatchLogic:");
        stringBuffer.append(this.f55693u);
        stringBuffer.append("\r\nIfAlllmageDone:");
        stringBuffer.append(this.f55694v);
        stringBuffer.append("\r\nifPopups:");
        stringBuffer.append(this.f55695w);
        return stringBuffer.toString();
    }

    public IntelligentMsgActionLogStruct p(String str) {
        this.f55681i = b("SearchQuery", str, true);
        return this;
    }
}
