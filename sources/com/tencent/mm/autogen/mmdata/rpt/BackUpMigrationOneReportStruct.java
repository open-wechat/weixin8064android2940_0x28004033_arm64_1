package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class BackUpMigrationOneReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52664d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f52665e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f52666f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52667g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52668h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f52669i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f52670j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f52671k = 0;

    @Override // ql3.a
    public int g() {
        return 26824;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52664d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52665e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52666f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52667g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52668h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52669i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52670j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52671k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f52664d);
        stringBuffer.append("\r\nPairDevice:0\r\nAction:");
        stringBuffer.append(this.f52665e);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f52666f);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f52667g);
        stringBuffer.append("\r\nSize:");
        stringBuffer.append(this.f52668h);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f52669i);
        stringBuffer.append("\r\nSize2:");
        stringBuffer.append(this.f52670j);
        stringBuffer.append("\r\nSize3:");
        stringBuffer.append(this.f52671k);
        return stringBuffer.toString();
    }
}
