package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class RelatedEmoticonActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57034d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f57035e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f57036f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57037g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57038h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57039i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f57040j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f57041k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f57042l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f57043m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f57044n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f57045o = "";

    @Override // ql3.a
    public int g() {
        return 18739;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57034d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57035e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57036f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57037g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57038h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57039i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57040j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57041k);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f57042l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57043m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57044n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57045o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57034d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f57035e);
        stringBuffer.append("\r\nSourcePid:");
        stringBuffer.append(this.f57036f);
        stringBuffer.append("\r\nSourceMd5:");
        stringBuffer.append(this.f57037g);
        stringBuffer.append("\r\nPid:");
        stringBuffer.append(this.f57038h);
        stringBuffer.append("\r\nMd5:");
        stringBuffer.append(this.f57039i);
        stringBuffer.append("\r\nIndex:");
        stringBuffer.append(this.f57040j);
        stringBuffer.append("\r\nMaxRowCount:");
        stringBuffer.append(this.f57041k);
        stringBuffer.append("\r\nIsFree:0\r\nType:0\r\nIsLocal:0\r\nIsFree2:");
        stringBuffer.append(this.f57042l);
        stringBuffer.append("\r\nType2:");
        stringBuffer.append(this.f57043m);
        stringBuffer.append("\r\nIsLocal2:");
        stringBuffer.append(this.f57044n);
        stringBuffer.append("\r\nChatID:");
        stringBuffer.append(this.f57045o);
        return stringBuffer.toString();
    }

    public RelatedEmoticonActionStruct p(String str) {
        this.f57045o = b("ChatID", str, true);
        return this;
    }

    public RelatedEmoticonActionStruct q(String str) {
        this.f57037g = b("SourceMd5", str, true);
        return this;
    }

    public RelatedEmoticonActionStruct r(String str) {
        this.f57036f = b("SourcePid", str, true);
        return this;
    }
}
