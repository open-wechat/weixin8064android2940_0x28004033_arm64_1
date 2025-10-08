package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MagicBrushReportRuntimeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56194d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56195e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56196f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56197g = "";

    @Override // ql3.a
    public int g() {
        return 26778;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56194d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56195e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56196f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56197g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizName:");
        stringBuffer.append(this.f56194d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f56195e);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f56196f);
        stringBuffer.append("\r\nExtras:");
        stringBuffer.append(this.f56197g);
        return stringBuffer.toString();
    }
}
