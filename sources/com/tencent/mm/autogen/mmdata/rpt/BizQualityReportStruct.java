package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class BizQualityReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52713d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f52714e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final String f52715f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f52716g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f52717h = "";

    @Override // ql3.a
    public int g() {
        return 26211;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52713d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52714e);
        stringBuffer.append(",0,0,0,0,0,0,0,0,0,0,0,");
        stringBuffer.append(this.f52715f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52716g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52717h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizTimeLineInfoDbType:");
        stringBuffer.append(this.f52713d);
        stringBuffer.append("\r\nBizTimeLineInfoDbMigrateOp:");
        stringBuffer.append(this.f52714e);
        stringBuffer.append("\r\nImpressionItemCount:0\r\nDataSetChangeCount:0\r\nInflateCount:0\r\nfillingCount:0\r\nCardAction:0\r\nATest:0\r\nBTest:0\r\nCTest:0\r\nDTest:0\r\nETest:0\r\nFTest:0\r\nStringTest1:");
        stringBuffer.append(this.f52715f);
        stringBuffer.append("\r\nStringTest2:");
        stringBuffer.append(this.f52716g);
        stringBuffer.append("\r\nStringTest3:");
        stringBuffer.append(this.f52717h);
        return stringBuffer.toString();
    }
}
