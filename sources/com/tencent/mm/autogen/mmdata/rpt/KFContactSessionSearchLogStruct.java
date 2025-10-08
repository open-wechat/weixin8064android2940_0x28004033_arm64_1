package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class KFContactSessionSearchLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55709d;

    /* renamed from: e, reason: collision with root package name */
    public long f55710e;

    /* renamed from: g, reason: collision with root package name */
    public long f55712g;

    /* renamed from: h, reason: collision with root package name */
    public long f55713h;

    /* renamed from: f, reason: collision with root package name */
    public String f55711f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55714i = "";

    @Override // ql3.a
    public int g() {
        return 29105;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55709d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55710e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55711f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55712g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55713h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55714i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f55709d);
        stringBuffer.append("\r\npageType:");
        stringBuffer.append(this.f55710e);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f55711f);
        stringBuffer.append("\r\nresCount:");
        stringBuffer.append(this.f55712g);
        stringBuffer.append("\r\nmatchType:");
        stringBuffer.append(this.f55713h);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f55714i);
        return stringBuffer.toString();
    }

    public KFContactSessionSearchLogStruct p(String str) {
        this.f55711f = b("query", str, true);
        return this;
    }

    public KFContactSessionSearchLogStruct q(String str) {
        this.f55714i = b("sessionid", str, true);
        return this;
    }
}
