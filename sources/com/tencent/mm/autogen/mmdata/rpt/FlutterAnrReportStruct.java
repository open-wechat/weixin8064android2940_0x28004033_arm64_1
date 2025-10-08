package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class FlutterAnrReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55293d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55294e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55295f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f55296g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55297h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55298i = "";

    @Override // ql3.a
    public int g() {
        return 27481;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55293d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55294e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55295f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55296g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55297h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55298i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("StackTrace:");
        stringBuffer.append(this.f55293d);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f55294e);
        stringBuffer.append("\r\nIsForeground:");
        stringBuffer.append(this.f55295f);
        stringBuffer.append("\r\nRevision:");
        stringBuffer.append(this.f55296g);
        stringBuffer.append("\r\nLiveEngineCount:0\r\nPhase:");
        stringBuffer.append(this.f55297h);
        stringBuffer.append("\r\nrev:");
        stringBuffer.append(this.f55298i);
        return stringBuffer.toString();
    }
}
