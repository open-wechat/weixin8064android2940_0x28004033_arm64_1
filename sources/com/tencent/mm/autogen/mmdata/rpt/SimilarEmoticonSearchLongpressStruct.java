package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class SimilarEmoticonSearchLongpressStruct extends a {

    /* renamed from: k, reason: collision with root package name */
    public long f57499k;

    /* renamed from: m, reason: collision with root package name */
    public long f57501m;

    /* renamed from: d, reason: collision with root package name */
    public String f57492d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57493e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57494f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f57495g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57496h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f57497i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57498j = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f57500l = "";

    /* renamed from: n, reason: collision with root package name */
    public long f57502n = 0;

    @Override // ql3.a
    public int g() {
        return 19651;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57492d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57493e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57494f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57495g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57496h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57497i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57498j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57499k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57500l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57501m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57502n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57492d);
        stringBuffer.append("\r\nSearchId:");
        stringBuffer.append(this.f57493e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57494f);
        stringBuffer.append("\r\nClickMD5:");
        stringBuffer.append(this.f57495g);
        stringBuffer.append("\r\nQueryMD5:");
        stringBuffer.append(this.f57496h);
        stringBuffer.append("\r\nOffset:");
        stringBuffer.append(this.f57497i);
        stringBuffer.append("\r\nPos:");
        stringBuffer.append(this.f57498j);
        stringBuffer.append("\r\nClientTimestamp:");
        stringBuffer.append(this.f57499k);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.f57500l);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f57501m);
        stringBuffer.append("\r\nTab:0\r\nIsSelf:");
        stringBuffer.append(this.f57502n);
        return stringBuffer.toString();
    }
}
