package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class FTSRelatedSugH5ReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53364e;

    /* renamed from: f, reason: collision with root package name */
    public long f53365f;

    /* renamed from: h, reason: collision with root package name */
    public long f53367h;

    /* renamed from: d, reason: collision with root package name */
    public String f53363d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53366g = "";

    @Override // ql3.a
    public int g() {
        return 22251;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53363d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53364e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53365f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53366g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53367h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Query:");
        stringBuffer.append(this.f53363d);
        stringBuffer.append("\r\nEnterTime:");
        stringBuffer.append(this.f53364e);
        stringBuffer.append("\r\nStayTime:");
        stringBuffer.append(this.f53365f);
        stringBuffer.append("\r\nInitUrl:");
        stringBuffer.append(this.f53366g);
        stringBuffer.append("\r\nPageCnt:");
        stringBuffer.append(this.f53367h);
        return stringBuffer.toString();
    }
}
