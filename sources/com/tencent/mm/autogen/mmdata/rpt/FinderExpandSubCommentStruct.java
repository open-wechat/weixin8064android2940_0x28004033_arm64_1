package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderExpandSubCommentStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53888d;

    /* renamed from: e, reason: collision with root package name */
    public long f53889e;

    /* renamed from: j, reason: collision with root package name */
    public long f53894j;

    /* renamed from: k, reason: collision with root package name */
    public long f53895k;

    /* renamed from: m, reason: collision with root package name */
    public long f53897m;

    /* renamed from: n, reason: collision with root package name */
    public long f53898n;

    /* renamed from: o, reason: collision with root package name */
    public long f53899o;

    /* renamed from: p, reason: collision with root package name */
    public long f53900p;

    /* renamed from: f, reason: collision with root package name */
    public String f53890f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53891g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53892h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53893i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53896l = "";

    @Override // ql3.a
    public int g() {
        return 19421;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53888d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53889e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53890f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53891g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53892h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53893i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53894j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53895k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53896l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53897m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53898n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53899o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53900p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExpandType:");
        stringBuffer.append(this.f53888d);
        stringBuffer.append("\r\nExpandCommentCount:");
        stringBuffer.append(this.f53889e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53890f);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f53891g);
        stringBuffer.append("\r\nFeedUsername:");
        stringBuffer.append(this.f53892h);
        stringBuffer.append("\r\nCommentUsername:");
        stringBuffer.append(this.f53893i);
        stringBuffer.append("\r\nCommentLikeCount:");
        stringBuffer.append(this.f53894j);
        stringBuffer.append("\r\nActionTime:");
        stringBuffer.append(this.f53895k);
        stringBuffer.append("\r\nCommentId:");
        stringBuffer.append(this.f53896l);
        stringBuffer.append("\r\nSubCommentCount:");
        stringBuffer.append(this.f53897m);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f53898n);
        stringBuffer.append("\r\nCommentRole:");
        stringBuffer.append(this.f53899o);
        stringBuffer.append("\r\nFeedScene:");
        stringBuffer.append(this.f53900p);
        return stringBuffer.toString();
    }
}
