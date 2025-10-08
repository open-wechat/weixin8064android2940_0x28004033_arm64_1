package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class ResortZipStartTimeReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f57074f;

    /* renamed from: h, reason: collision with root package name */
    public long f57076h;

    /* renamed from: j, reason: collision with root package name */
    public long f57078j;

    /* renamed from: k, reason: collision with root package name */
    public int f57079k;

    /* renamed from: d, reason: collision with root package name */
    public final String f57072d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57073e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57075g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57077i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57080l = "";

    @Override // ql3.a
    public int g() {
        return 26008;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57072d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57073e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57074f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57075g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57076h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57077i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57078j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57079k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57080l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActivityName:");
        stringBuffer.append(this.f57072d);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f57073e);
        stringBuffer.append("\r\nStartCostTime:");
        stringBuffer.append(this.f57074f);
        stringBuffer.append("\r\nresourceName:");
        stringBuffer.append(this.f57075g);
        stringBuffer.append("\r\nresourceType:");
        stringBuffer.append(this.f57076h);
        stringBuffer.append("\r\nisFirstLoad:0\r\ncpuModel:");
        stringBuffer.append(this.f57077i);
        stringBuffer.append("\r\ndevLevel:");
        stringBuffer.append(this.f57078j);
        stringBuffer.append("\r\nloadTimes:");
        stringBuffer.append(this.f57079k);
        stringBuffer.append("\r\nloadScene:0\r\nprocessName:");
        stringBuffer.append(this.f57080l);
        return stringBuffer.toString();
    }
}
