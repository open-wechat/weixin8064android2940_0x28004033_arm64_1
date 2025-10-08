package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AppBrandDataTransferTimeCostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52468d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52469e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f52470f = "";

    @Override // ql3.a
    public int g() {
        return 17948;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52468d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52469e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f52470f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f52468d);
        stringBuffer.append("\r\nTimeCostMs:0\r\nTransferPath:");
        stringBuffer.append(this.f52469e);
        stringBuffer.append("\r\nTransferSuccess:0\r\nisNeedTransfer:0\r\nerrorMsg:");
        stringBuffer.append(this.f52470f);
        return stringBuffer.toString();
    }
}
