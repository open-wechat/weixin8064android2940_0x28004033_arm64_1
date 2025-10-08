package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FavUploadFailReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53500d;

    /* renamed from: e, reason: collision with root package name */
    public String f53501e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f53502f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f53503g;

    /* renamed from: h, reason: collision with root package name */
    public long f53504h;

    @Override // ql3.a
    public int g() {
        return 28115;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53500d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53501e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53502f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53503g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53504h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ErrorCode:");
        stringBuffer.append(this.f53500d);
        stringBuffer.append("\r\nErrorMsg:");
        stringBuffer.append(this.f53501e);
        stringBuffer.append("\r\nCdnCode:");
        stringBuffer.append(this.f53502f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53503g);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f53504h);
        return stringBuffer.toString();
    }
}
