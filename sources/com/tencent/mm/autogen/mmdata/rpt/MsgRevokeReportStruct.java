package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MsgRevokeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56384d;

    /* renamed from: e, reason: collision with root package name */
    public long f56385e;

    /* renamed from: f, reason: collision with root package name */
    public long f56386f;

    /* renamed from: g, reason: collision with root package name */
    public long f56387g;

    /* renamed from: h, reason: collision with root package name */
    public long f56388h;

    /* renamed from: i, reason: collision with root package name */
    public long f56389i;

    @Override // ql3.a
    public int g() {
        return 27627;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56384d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56385e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56386f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56387g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56388h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56389i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RevokeType:");
        stringBuffer.append(this.f56384d);
        stringBuffer.append("\r\nMsgID:");
        stringBuffer.append(this.f56385e);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f56386f);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f56387g);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f56388h);
        stringBuffer.append("\r\nInnerType:");
        stringBuffer.append(this.f56389i);
        return stringBuffer.toString();
    }
}
