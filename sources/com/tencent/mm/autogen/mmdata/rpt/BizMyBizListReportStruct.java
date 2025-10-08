package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class BizMyBizListReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52700d;

    /* renamed from: e, reason: collision with root package name */
    public long f52701e;

    /* renamed from: f, reason: collision with root package name */
    public String f52702f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f52703g;

    /* renamed from: h, reason: collision with root package name */
    public long f52704h;

    @Override // ql3.a
    public int g() {
        return 27270;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52700d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52701e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52702f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52703g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52704h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionType:");
        stringBuffer.append(this.f52700d);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f52701e);
        stringBuffer.append("\r\nbizusername:");
        stringBuffer.append(this.f52702f);
        stringBuffer.append("\r\nexposeMsTime:0\r\nclickMsTime:");
        stringBuffer.append(this.f52703g);
        stringBuffer.append("\r\nisStar:");
        stringBuffer.append(this.f52704h);
        return stringBuffer.toString();
    }
}
