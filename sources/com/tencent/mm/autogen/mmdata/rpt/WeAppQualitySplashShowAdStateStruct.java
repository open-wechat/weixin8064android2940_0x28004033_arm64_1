package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySplashShowAdStateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59797d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59798e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59799f;

    /* renamed from: g, reason: collision with root package name */
    public long f59800g;

    /* renamed from: h, reason: collision with root package name */
    public long f59801h;

    /* renamed from: i, reason: collision with root package name */
    public long f59802i;

    /* renamed from: j, reason: collision with root package name */
    public long f59803j;

    /* renamed from: k, reason: collision with root package name */
    public long f59804k;

    /* renamed from: l, reason: collision with root package name */
    public long f59805l;

    @Override // ql3.a
    public int g() {
        return 33080;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59797d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59798e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59799f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59800g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59801h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59802i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59803j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59804k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59805l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59797d);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59798e);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59799f);
        stringBuffer.append("\r\nAppOpenMode:");
        stringBuffer.append(this.f59800g);
        stringBuffer.append("\r\nTimeStampInMs:");
        stringBuffer.append(this.f59801h);
        stringBuffer.append("\r\nShowAdState:");
        stringBuffer.append(this.f59802i);
        stringBuffer.append("\r\nAppExitMidway:");
        stringBuffer.append(this.f59803j);
        stringBuffer.append("\r\nExtra1:");
        stringBuffer.append(this.f59804k);
        stringBuffer.append("\r\nPreloadStatus:");
        stringBuffer.append(this.f59805l);
        return stringBuffer.toString();
    }
}
