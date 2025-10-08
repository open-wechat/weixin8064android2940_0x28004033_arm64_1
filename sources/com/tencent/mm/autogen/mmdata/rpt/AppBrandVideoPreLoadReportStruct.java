package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AppBrandVideoPreLoadReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52566d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52567e = 0;

    /* renamed from: f, reason: collision with root package name */
    public fl.a f52568f;

    @Override // ql3.a
    public int g() {
        return 15586;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52566d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52567e);
        stringBuffer.append(",");
        fl.a aVar = this.f52568f;
        stringBuffer.append(aVar != null ? aVar.f230745d : -1);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Url:");
        stringBuffer.append(this.f52566d);
        stringBuffer.append("\r\nDownLoadCostStampMs:");
        stringBuffer.append(this.f52567e);
        stringBuffer.append("\r\nPreLoadStatus:");
        stringBuffer.append(this.f52568f);
        return stringBuffer.toString();
    }
}
