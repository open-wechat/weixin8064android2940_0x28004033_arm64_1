package com.tencent.mm.autogen.mmdata.rpt;

import fl.b0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityPageframeInjectStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public b0 f59720g;

    /* renamed from: d, reason: collision with root package name */
    public String f59717d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59718e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59719f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59721h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59722i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59723j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59724k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59725l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59726m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59727n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59728o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59729p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f59730q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f59731r = "";

    @Override // ql3.a
    public int g() {
        return 16005;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59717d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59718e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59719f);
        stringBuffer.append(",");
        b0 b0Var = this.f59720g;
        stringBuffer.append(b0Var != null ? b0Var.f230766d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59721h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59722i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59723j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59724k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59725l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59726m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59727n);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59728o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59729p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59730q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59731r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59717d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59718e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59719f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59720g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59721h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59722i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59723j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59724k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59725l);
        stringBuffer.append("\r\npackage:");
        stringBuffer.append(this.f59726m);
        stringBuffer.append("\r\nfileSize:");
        stringBuffer.append(this.f59727n);
        stringBuffer.append("\r\nisPreloadPageFrame:0\r\nuseCodeCache:");
        stringBuffer.append(this.f59728o);
        stringBuffer.append("\r\nengineType:");
        stringBuffer.append(this.f59729p);
        stringBuffer.append("\r\nengineVersion:");
        stringBuffer.append(this.f59730q);
        stringBuffer.append("\r\nlazyLoadKey:");
        stringBuffer.append(this.f59731r);
        return stringBuffer.toString();
    }
}
