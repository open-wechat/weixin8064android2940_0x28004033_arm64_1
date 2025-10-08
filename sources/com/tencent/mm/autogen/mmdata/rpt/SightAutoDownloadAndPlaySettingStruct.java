package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SightAutoDownloadAndPlaySettingStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57462d;

    /* renamed from: e, reason: collision with root package name */
    public int f57463e;

    /* renamed from: f, reason: collision with root package name */
    public int f57464f;

    /* renamed from: g, reason: collision with root package name */
    public int f57465g;

    /* renamed from: h, reason: collision with root package name */
    public int f57466h;

    /* renamed from: i, reason: collision with root package name */
    public int f57467i;

    @Override // ql3.a
    public int g() {
        return 17504;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57462d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57463e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57464f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57465g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57466h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57467i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReportScene:");
        stringBuffer.append(this.f57462d);
        stringBuffer.append("\r\nResourceAutoDownload:");
        stringBuffer.append(this.f57463e);
        stringBuffer.append("\r\nImageSaveLocal:");
        stringBuffer.append(this.f57464f);
        stringBuffer.append("\r\nSightSaveLocal:");
        stringBuffer.append(this.f57465g);
        stringBuffer.append("\r\nSightAutoPlay:");
        stringBuffer.append(this.f57466h);
        stringBuffer.append("\r\nVoiceImproveQuality:0\r\nImageIdentify:");
        stringBuffer.append(this.f57467i);
        return stringBuffer.toString();
    }
}
