package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SendFileActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57262d;

    /* renamed from: e, reason: collision with root package name */
    public long f57263e;

    /* renamed from: f, reason: collision with root package name */
    public String f57264f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57265g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57266h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f57267i;

    @Override // ql3.a
    public int g() {
        return 22579;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57262d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57263e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57264f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57265g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57266h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57267i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f57262d);
        stringBuffer.append("\r\nFileSize:");
        stringBuffer.append(this.f57263e);
        stringBuffer.append("\r\nFileExt:");
        stringBuffer.append(this.f57264f);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f57265g);
        stringBuffer.append("\r\nMsgSvrId:");
        stringBuffer.append(this.f57266h);
        stringBuffer.append("\r\nLogVersionlog:");
        stringBuffer.append(this.f57267i);
        return stringBuffer.toString();
    }
}
