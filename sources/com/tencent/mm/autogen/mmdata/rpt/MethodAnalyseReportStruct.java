package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MethodAnalyseReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56308d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f56309e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final String f56310f = "";

    /* renamed from: g, reason: collision with root package name */
    public final int f56311g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f56312h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f56313i = -1;

    @Override // ql3.a
    public int g() {
        return 27450;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56308d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56309e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56310f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56311g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56312h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56313i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MethodName:");
        stringBuffer.append(this.f56308d);
        stringBuffer.append("\r\nMethodCostMs:");
        stringBuffer.append(this.f56309e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f56310f);
        stringBuffer.append("\r\nFrameIndex:");
        stringBuffer.append(this.f56311g);
        stringBuffer.append("\r\nMethodTrace:");
        stringBuffer.append(this.f56312h);
        stringBuffer.append("\r\nEnableImrove:");
        stringBuffer.append(this.f56313i);
        return stringBuffer.toString();
    }
}
