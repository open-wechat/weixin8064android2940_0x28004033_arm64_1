package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveOverPageReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54396d;

    /* renamed from: f, reason: collision with root package name */
    public long f54398f;

    /* renamed from: e, reason: collision with root package name */
    public String f54397e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54399g = "";

    @Override // ql3.a
    public int g() {
        return 21919;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54396d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54397e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54398f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54399g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f54396d);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f54397e);
        stringBuffer.append("\r\nActionTimeMs:");
        stringBuffer.append(this.f54398f);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f54399g);
        return stringBuffer.toString();
    }
}
