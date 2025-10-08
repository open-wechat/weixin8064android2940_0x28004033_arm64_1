package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class ChatMethodAnalyseReporttStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52922d = "";

    /* renamed from: e, reason: collision with root package name */
    public final int f52923e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final String f52924f = "";

    /* renamed from: g, reason: collision with root package name */
    public final int f52925g = -1;

    /* renamed from: h, reason: collision with root package name */
    public final String f52926h = "";

    /* renamed from: i, reason: collision with root package name */
    public final int f52927i = -1;

    /* renamed from: j, reason: collision with root package name */
    public final int f52928j = -1;

    @Override // ql3.a
    public int g() {
        return 30250;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52922d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52923e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52924f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52925g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52926h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52927i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52928j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MethodName:");
        stringBuffer.append(this.f52922d);
        stringBuffer.append("\r\nMethodCostMs:");
        stringBuffer.append(this.f52923e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52924f);
        stringBuffer.append("\r\nFrameIndex:");
        stringBuffer.append(this.f52925g);
        stringBuffer.append("\r\nMethodTrace:");
        stringBuffer.append(this.f52926h);
        stringBuffer.append("\r\nEnableImrove:");
        stringBuffer.append(this.f52927i);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f52928j);
        return stringBuffer.toString();
    }
}
