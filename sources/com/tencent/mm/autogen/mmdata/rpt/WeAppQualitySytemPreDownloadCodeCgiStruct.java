package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WeAppQualitySytemPreDownloadCodeCgiStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59903d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59904e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59905f;

    /* renamed from: g, reason: collision with root package name */
    public long f59906g;

    /* renamed from: h, reason: collision with root package name */
    public long f59907h;

    /* renamed from: i, reason: collision with root package name */
    public long f59908i;

    /* renamed from: j, reason: collision with root package name */
    public long f59909j;

    /* renamed from: k, reason: collision with root package name */
    public int f59910k;

    /* renamed from: l, reason: collision with root package name */
    public long f59911l;

    @Override // ql3.a
    public int g() {
        return 18866;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59903d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59904e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59905f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59906g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59907h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59908i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59909j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59910k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59911l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f59903d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59904e);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59905f);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59906g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59907h);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59908i);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59909j);
        stringBuffer.append("\r\nRet:");
        stringBuffer.append(this.f59910k);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59911l);
        return stringBuffer.toString();
    }
}
