package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class GroupUpgradeGuideFlowStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55561e;

    /* renamed from: d, reason: collision with root package name */
    public String f55560d = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55562f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55563g = 0;

    @Override // ql3.a
    public int g() {
        return 19353;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55560d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55561e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55562f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55563g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Roomid:");
        stringBuffer.append(this.f55560d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55561e);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f55562f);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f55563g);
        return stringBuffer.toString();
    }
}
