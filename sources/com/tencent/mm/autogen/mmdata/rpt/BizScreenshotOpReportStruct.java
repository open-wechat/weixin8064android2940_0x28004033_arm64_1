package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class BizScreenshotOpReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52725d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52726e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52727f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52728g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52729h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f52730i = 0;

    @Override // ql3.a
    public int g() {
        return 34318;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52725d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52726e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52727f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52728g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52729h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52730i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("url:");
        stringBuffer.append(this.f52725d);
        stringBuffer.append("\r\nbiz:");
        stringBuffer.append(this.f52726e);
        stringBuffer.append("\r\nmid:");
        stringBuffer.append(this.f52727f);
        stringBuffer.append("\r\nidx:");
        stringBuffer.append(this.f52728g);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f52729h);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f52730i);
        return stringBuffer.toString();
    }
}
