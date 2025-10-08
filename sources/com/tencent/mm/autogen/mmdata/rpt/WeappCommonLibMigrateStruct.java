package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeappCommonLibMigrateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f60025d;

    /* renamed from: e, reason: collision with root package name */
    public String f60026e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f60027f;

    /* renamed from: g, reason: collision with root package name */
    public int f60028g;

    @Override // ql3.a
    public int g() {
        return 34666;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60025d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60026e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60027f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60028g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("State:");
        stringBuffer.append(this.f60025d);
        stringBuffer.append("\r\nErrorMsg:");
        stringBuffer.append(this.f60026e);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f60027f);
        stringBuffer.append("\r\nVersion:");
        stringBuffer.append(this.f60028g);
        return stringBuffer.toString();
    }
}
