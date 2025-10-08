package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SendFileWithSourceStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57283e;

    /* renamed from: g, reason: collision with root package name */
    public long f57285g;

    /* renamed from: d, reason: collision with root package name */
    public String f57282d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57284f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57286h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57287i = "";

    @Override // ql3.a
    public int g() {
        return 34826;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57282d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57283e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57284f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57285g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57286h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57287i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToUsername:");
        stringBuffer.append(this.f57282d);
        stringBuffer.append("\r\nFileSize:");
        stringBuffer.append(this.f57283e);
        stringBuffer.append("\r\nFileExt:");
        stringBuffer.append(this.f57284f);
        stringBuffer.append("\r\nFileSource:");
        stringBuffer.append(this.f57285g);
        stringBuffer.append("\r\nFileId:");
        stringBuffer.append(this.f57286h);
        stringBuffer.append("\r\nMsgSvrId:");
        stringBuffer.append(this.f57287i);
        return stringBuffer.toString();
    }
}
