package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class SpamMediaToEmojiOPStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57932d;

    /* renamed from: e, reason: collision with root package name */
    public long f57933e;

    /* renamed from: f, reason: collision with root package name */
    public long f57934f;

    /* renamed from: g, reason: collision with root package name */
    public long f57935g;

    @Override // ql3.a
    public int g() {
        return 21321;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57932d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57933e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57934f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57935g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MsgSvrId:");
        stringBuffer.append(this.f57932d);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f57933e);
        stringBuffer.append("\r\nBanType:");
        stringBuffer.append(this.f57934f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f57935g);
        return stringBuffer.toString();
    }
}
