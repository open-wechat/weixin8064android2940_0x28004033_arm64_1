package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ForwardToWeWorkStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55400d;

    /* renamed from: f, reason: collision with root package name */
    public long f55402f;

    /* renamed from: g, reason: collision with root package name */
    public long f55403g;

    /* renamed from: i, reason: collision with root package name */
    public long f55405i;

    /* renamed from: e, reason: collision with root package name */
    public String f55401e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55404h = "";

    @Override // ql3.a
    public int g() {
        return 27331;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55400d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55401e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55402f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55403g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55404h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55405i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55400d);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f55401e);
        stringBuffer.append("\r\nForwardType:");
        stringBuffer.append(this.f55402f);
        stringBuffer.append("\r\nMsgCnt:");
        stringBuffer.append(this.f55403g);
        stringBuffer.append("\r\nMsgTypes:");
        stringBuffer.append(this.f55404h);
        stringBuffer.append("\r\nBizSource:");
        stringBuffer.append(this.f55405i);
        return stringBuffer.toString();
    }

    public ForwardToWeWorkStruct p(String str) {
        this.f55404h = b("MsgTypes", str, true);
        return this;
    }
}
