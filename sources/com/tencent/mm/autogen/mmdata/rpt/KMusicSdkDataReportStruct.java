package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class KMusicSdkDataReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55715d;

    /* renamed from: e, reason: collision with root package name */
    public String f55716e = "";

    @Override // ql3.a
    public int g() {
        return 33147;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55715d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55716e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f55715d);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f55716e);
        return stringBuffer.toString();
    }
}
