package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class BrandTmplExposeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52740d;

    /* renamed from: e, reason: collision with root package name */
    public long f52741e;

    /* renamed from: f, reason: collision with root package name */
    public String f52742f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52743g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52744h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52745i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f52746j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52747k = "";

    @Override // ql3.a
    public int g() {
        return 28222;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52740d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52741e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52742f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52743g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52744h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52745i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52746j);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f52747k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("opType:");
        stringBuffer.append(this.f52740d);
        stringBuffer.append("\r\nopTime:");
        stringBuffer.append(this.f52741e);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f52742f);
        stringBuffer.append("\r\ntemplateId:");
        stringBuffer.append(this.f52743g);
        stringBuffer.append("\r\ntemplateTitle:");
        stringBuffer.append(this.f52744h);
        stringBuffer.append("\r\ntemplateContent:");
        stringBuffer.append(this.f52745i);
        stringBuffer.append("\r\ncomplainReason:");
        stringBuffer.append(this.f52746j);
        stringBuffer.append("\r\nisAgreeScreenshot:0\r\nisComplainSuccess:0\r\nobjectType:");
        stringBuffer.append(this.f52747k);
        return stringBuffer.toString();
    }
}
