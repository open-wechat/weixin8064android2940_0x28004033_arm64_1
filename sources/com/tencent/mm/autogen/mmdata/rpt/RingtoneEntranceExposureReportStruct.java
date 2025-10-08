package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class RingtoneEntranceExposureReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57137d;

    /* renamed from: e, reason: collision with root package name */
    public long f57138e;

    /* renamed from: f, reason: collision with root package name */
    public String f57139f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57140g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57141h = "";

    @Override // ql3.a
    public int g() {
        return 24336;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57137d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57138e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57139f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57140g);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f57141h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("wording_type:");
        stringBuffer.append(this.f57137d);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f57138e);
        stringBuffer.append("\r\nwording:");
        stringBuffer.append(this.f57139f);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f57140g);
        stringBuffer.append("\r\ntouin:0\r\ntitle_type:0\r\nUserName:");
        stringBuffer.append(this.f57141h);
        return stringBuffer.toString();
    }
}
