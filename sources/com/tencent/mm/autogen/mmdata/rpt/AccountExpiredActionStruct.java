package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class AccountExpiredActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52353d;

    /* renamed from: e, reason: collision with root package name */
    public long f52354e;

    /* renamed from: f, reason: collision with root package name */
    public String f52355f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52356g = "";

    @Override // ql3.a
    public int g() {
        return 22500;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52353d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52354e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52355f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52356g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("errType:");
        stringBuffer.append(this.f52353d);
        stringBuffer.append("\r\nerrCode:");
        stringBuffer.append(this.f52354e);
        stringBuffer.append("\r\nerrMsg:");
        stringBuffer.append(this.f52355f);
        stringBuffer.append("\r\nlastKickReason:");
        stringBuffer.append(this.f52356g);
        return stringBuffer.toString();
    }
}
