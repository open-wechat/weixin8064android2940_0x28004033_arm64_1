package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsPermissionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57765d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57766e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f57767f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f57768g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f57769h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f57770i = -1;

    @Override // ql3.a
    public int g() {
        return 18197;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57765d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57766e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57767f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57768g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57769h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57770i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f57765d);
        stringBuffer.append("\r\nPublishId:");
        stringBuffer.append(this.f57766e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f57767f);
        stringBuffer.append("\r\nOnDestroyAction:");
        stringBuffer.append(this.f57768g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57769h);
        stringBuffer.append("\r\nStayTime:");
        stringBuffer.append(this.f57770i);
        return stringBuffer.toString();
    }
}
