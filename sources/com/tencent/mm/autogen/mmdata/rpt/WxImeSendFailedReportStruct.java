package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WxImeSendFailedReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60092d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60093e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60094f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f60095g;

    @Override // ql3.a
    public int g() {
        return 28540;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60092d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60093e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60094f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60095g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("currentImePacketName:");
        stringBuffer.append(this.f60092d);
        stringBuffer.append("\r\ncurrentImePacketNameMd5:");
        stringBuffer.append(this.f60093e);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f60094f);
        stringBuffer.append("\r\nemojiMd5Empty:");
        stringBuffer.append(this.f60095g);
        return stringBuffer.toString();
    }
}
