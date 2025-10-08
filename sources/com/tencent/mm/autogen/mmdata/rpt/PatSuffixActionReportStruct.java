package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class PatSuffixActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56925d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f56926e;

    /* renamed from: f, reason: collision with root package name */
    public int f56927f;

    /* renamed from: g, reason: collision with root package name */
    public int f56928g;

    @Override // ql3.a
    public int g() {
        return 20379;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56925d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56926e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56927f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56928g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f56925d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56926e);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f56927f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56928g);
        return stringBuffer.toString();
    }
}
