package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class WebviewFullSnapshotActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60043d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f60044e;

    /* renamed from: f, reason: collision with root package name */
    public long f60045f;

    /* renamed from: g, reason: collision with root package name */
    public long f60046g;

    @Override // ql3.a
    public int g() {
        return 26496;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60043d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60044e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60045f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60046g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PageUrl:");
        stringBuffer.append(this.f60043d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f60044e);
        stringBuffer.append("\r\neditedFlag:");
        stringBuffer.append(this.f60045f);
        stringBuffer.append("\r\nTriggerSource:");
        stringBuffer.append(this.f60046g);
        return stringBuffer.toString();
    }

    public WebviewFullSnapshotActionReportStruct p(String str) {
        this.f60043d = b("PageUrl", str, true);
        return this;
    }
}
