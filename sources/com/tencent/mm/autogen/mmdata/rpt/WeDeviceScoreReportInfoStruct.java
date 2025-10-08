package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class WeDeviceScoreReportInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f59998d;

    /* renamed from: e, reason: collision with root package name */
    public int f59999e;

    /* renamed from: f, reason: collision with root package name */
    public int f60000f;

    /* renamed from: g, reason: collision with root package name */
    public final String f60001g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60002h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f60003i;

    @Override // ql3.a
    public int g() {
        return 26660;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59998d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59999e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60000f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60001g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60002h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60003i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CPUDeviceScore:");
        stringBuffer.append(this.f59998d);
        stringBuffer.append("\r\nMtlDeviceScore:0\r\nOclDeviceScore:");
        stringBuffer.append(this.f59999e);
        stringBuffer.append("\r\nBinaryArch:");
        stringBuffer.append(this.f60000f);
        stringBuffer.append("\r\nSocName:");
        stringBuffer.append(this.f60001g);
        stringBuffer.append("\r\nNeedBenchScore:");
        stringBuffer.append(this.f60002h);
        stringBuffer.append("\r\nBenchScoreCost:");
        stringBuffer.append(this.f60003i);
        return stringBuffer.toString();
    }
}
