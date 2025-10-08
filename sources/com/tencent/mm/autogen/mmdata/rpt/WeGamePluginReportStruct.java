package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WeGamePluginReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60004d;

    /* renamed from: e, reason: collision with root package name */
    public long f60005e;

    /* renamed from: f, reason: collision with root package name */
    public String f60006f = "";

    @Override // ql3.a
    public int g() {
        return 29695;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60004d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60005e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60006f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizObject:");
        stringBuffer.append(this.f60004d);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f60005e);
        stringBuffer.append("\r\nBizContent:");
        stringBuffer.append(this.f60006f);
        return stringBuffer.toString();
    }
}
