package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderChatListStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53758d;

    /* renamed from: e, reason: collision with root package name */
    public long f53759e;

    /* renamed from: f, reason: collision with root package name */
    public long f53760f;

    /* renamed from: h, reason: collision with root package name */
    public long f53762h;

    /* renamed from: i, reason: collision with root package name */
    public long f53763i;

    /* renamed from: j, reason: collision with root package name */
    public long f53764j;

    /* renamed from: k, reason: collision with root package name */
    public long f53765k;

    /* renamed from: l, reason: collision with root package name */
    public long f53766l;

    /* renamed from: m, reason: collision with root package name */
    public long f53767m;

    /* renamed from: n, reason: collision with root package name */
    public long f53768n;

    /* renamed from: g, reason: collision with root package name */
    public String f53761g = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53769o = "";

    @Override // ql3.a
    public int g() {
        return 20688;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53758d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53759e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53760f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53761g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53762h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53763i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53764j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53765k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53766l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53767m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53768n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53769o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("myAccountType:");
        stringBuffer.append(this.f53758d);
        stringBuffer.append("\r\nisGreetSession:");
        stringBuffer.append(this.f53759e);
        stringBuffer.append("\r\nfromCommentScene:");
        stringBuffer.append(this.f53760f);
        stringBuffer.append("\r\nchatlistSessionid:");
        stringBuffer.append(this.f53761g);
        stringBuffer.append("\r\nexposeSessionCount:");
        stringBuffer.append(this.f53762h);
        stringBuffer.append("\r\nexposeChatCount:");
        stringBuffer.append(this.f53763i);
        stringBuffer.append("\r\nsessionClickCount:");
        stringBuffer.append(this.f53764j);
        stringBuffer.append("\r\nopenSessionCount:");
        stringBuffer.append(this.f53765k);
        stringBuffer.append("\r\ndelSessionCount:");
        stringBuffer.append(this.f53766l);
        stringBuffer.append("\r\nstayDuration:");
        stringBuffer.append(this.f53767m);
        stringBuffer.append("\r\ndotClickCount:");
        stringBuffer.append(this.f53768n);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f53769o);
        return stringBuffer.toString();
    }
}
