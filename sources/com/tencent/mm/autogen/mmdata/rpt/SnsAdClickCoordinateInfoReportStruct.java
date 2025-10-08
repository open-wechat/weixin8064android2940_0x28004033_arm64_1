package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsAdClickCoordinateInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57517d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f57518e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f57519f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f57520g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f57521h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57522i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57523j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57524k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57525l = "";

    @Override // ql3.a
    public int g() {
        return 23600;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57517d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57518e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57519f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57520g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57521h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57522i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57523j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57524k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57525l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContentW:");
        stringBuffer.append(this.f57517d);
        stringBuffer.append("\r\nContentH:");
        stringBuffer.append(this.f57518e);
        stringBuffer.append("\r\nClickX:");
        stringBuffer.append(this.f57519f);
        stringBuffer.append("\r\nClickY:");
        stringBuffer.append(this.f57520g);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f57521h);
        stringBuffer.append("\r\nSnsId:");
        stringBuffer.append(this.f57522i);
        stringBuffer.append("\r\nUxinfo:");
        stringBuffer.append(this.f57523j);
        stringBuffer.append("\r\nExtra1:");
        stringBuffer.append(this.f57524k);
        stringBuffer.append("\r\nExtra2:");
        stringBuffer.append(this.f57525l);
        return stringBuffer.toString();
    }
}
