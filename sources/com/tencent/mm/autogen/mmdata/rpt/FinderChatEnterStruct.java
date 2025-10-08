package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FinderChatEnterStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53745d;

    /* renamed from: e, reason: collision with root package name */
    public long f53746e;

    /* renamed from: k, reason: collision with root package name */
    public long f53752k;

    /* renamed from: m, reason: collision with root package name */
    public long f53754m;

    /* renamed from: n, reason: collision with root package name */
    public long f53755n;

    /* renamed from: o, reason: collision with root package name */
    public long f53756o;

    /* renamed from: p, reason: collision with root package name */
    public long f53757p;

    /* renamed from: f, reason: collision with root package name */
    public String f53747f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53748g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53749h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53750i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53751j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53753l = "";

    @Override // ql3.a
    public int g() {
        return 20691;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53745d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53746e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53747f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53748g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53749h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53750i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53751j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53752k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53753l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53754m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53755n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53756o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53757p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("fromCommentScene:");
        stringBuffer.append(this.f53745d);
        stringBuffer.append("\r\nmyAccountType:");
        stringBuffer.append(this.f53746e);
        stringBuffer.append("\r\ntalkerUsername:");
        stringBuffer.append(this.f53747f);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53748g);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f53749h);
        stringBuffer.append("\r\nchatListSessionid:");
        stringBuffer.append(this.f53750i);
        stringBuffer.append("\r\nchatSessionid:");
        stringBuffer.append(this.f53751j);
        stringBuffer.append("\r\nstayDuration:");
        stringBuffer.append(this.f53752k);
        stringBuffer.append("\r\nchatName:");
        stringBuffer.append(this.f53753l);
        stringBuffer.append("\r\nreddotCount:");
        stringBuffer.append(this.f53754m);
        stringBuffer.append("\r\nnewReceiveMsgCount:");
        stringBuffer.append(this.f53755n);
        stringBuffer.append("\r\nnewSendMsgCount:");
        stringBuffer.append(this.f53756o);
        stringBuffer.append("\r\nopenChatInfoCount:");
        stringBuffer.append(this.f53757p);
        return stringBuffer.toString();
    }
}
