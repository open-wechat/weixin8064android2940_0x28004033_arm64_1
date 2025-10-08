package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class BizBrandTLCardRecycleReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52693d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52694e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f52695f = "";

    @Override // ql3.a
    public int g() {
        return 27268;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,0,");
        stringBuffer.append(this.f52693d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52694e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f52695f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("IsRetrieved:0\r\nStyle:0\r\nRetrieveType:0\r\nFinderId:");
        stringBuffer.append(this.f52693d);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f52694e);
        stringBuffer.append("\r\nStyleInfo:0\r\nShowFinder:0\r\nSessionId:");
        stringBuffer.append(this.f52695f);
        return stringBuffer.toString();
    }
}
