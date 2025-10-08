package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderInteractionSearchStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public int f54126h;

    /* renamed from: i, reason: collision with root package name */
    public int f54127i;

    /* renamed from: j, reason: collision with root package name */
    public int f54128j;

    /* renamed from: k, reason: collision with root package name */
    public int f54129k;

    /* renamed from: n, reason: collision with root package name */
    public int f54132n;

    /* renamed from: p, reason: collision with root package name */
    public int f54134p;

    /* renamed from: d, reason: collision with root package name */
    public String f54122d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54123e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54124f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54125g = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54130l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54131m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54133o = "";

    /* renamed from: q, reason: collision with root package name */
    public String f54135q = "";

    @Override // ql3.a
    public int g() {
        return 26093;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54122d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54123e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54124f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54125g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54126h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54127i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54128j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54129k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54130l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54131m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54132n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54133o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54134p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54135q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54122d);
        stringBuffer.append("\r\nClicktabcontextId:");
        stringBuffer.append(this.f54123e);
        stringBuffer.append("\r\nSearchSessionId:");
        stringBuffer.append(this.f54124f);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.f54125g);
        stringBuffer.append("\r\nEventType:");
        stringBuffer.append(this.f54126h);
        stringBuffer.append("\r\nSearchScene:");
        stringBuffer.append(this.f54127i);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f54128j);
        stringBuffer.append("\r\nSearchType:");
        stringBuffer.append(this.f54129k);
        stringBuffer.append("\r\nTagText:");
        stringBuffer.append(this.f54130l);
        stringBuffer.append("\r\nQueryText:");
        stringBuffer.append(this.f54131m);
        stringBuffer.append("\r\nItemCount:");
        stringBuffer.append(this.f54132n);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f54133o);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f54134p);
        stringBuffer.append("\r\nContextID:");
        stringBuffer.append(this.f54135q);
        return stringBuffer.toString();
    }
}
