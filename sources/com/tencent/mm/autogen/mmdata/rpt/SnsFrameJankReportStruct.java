package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class SnsFrameJankReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57665d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57666e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f57667f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f57668g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f57669h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f57670i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f57671j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f57672k = "";

    @Override // ql3.a
    public int g() {
        return 26077;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57665d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57666e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57667f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57668g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57669h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57670i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57671j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57672k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57665d);
        stringBuffer.append("\r\nFrameStartNanos:");
        stringBuffer.append(this.f57666e);
        stringBuffer.append("\r\nFrameDurationUiNanos:");
        stringBuffer.append(this.f57667f);
        stringBuffer.append("\r\nFrameDurationCpuNanos:");
        stringBuffer.append(this.f57668g);
        stringBuffer.append("\r\nFrameOverrunNanos:");
        stringBuffer.append(this.f57669h);
        stringBuffer.append("\r\nJankState:");
        stringBuffer.append(this.f57670i);
        stringBuffer.append("\r\nEnableItemImprove:");
        stringBuffer.append(this.f57671j);
        stringBuffer.append("\r\nCpuInfo:");
        stringBuffer.append(this.f57672k);
        return stringBuffer.toString();
    }
}
