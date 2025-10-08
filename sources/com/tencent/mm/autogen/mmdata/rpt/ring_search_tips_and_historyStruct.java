package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class ring_search_tips_and_historyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60244d;

    /* renamed from: e, reason: collision with root package name */
    public String f60245e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60246f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f60247g;

    @Override // ql3.a
    public int g() {
        return 29537;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60244d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60245e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60246f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60247g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f60244d);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f60245e);
        stringBuffer.append("\r\nsearch_request_id:");
        stringBuffer.append(this.f60246f);
        stringBuffer.append("\r\nclk_position:");
        stringBuffer.append(this.f60247g);
        return stringBuffer.toString();
    }
}
