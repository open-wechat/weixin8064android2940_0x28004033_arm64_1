package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAPrefetchHitPkgStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f59098i;

    /* renamed from: d, reason: collision with root package name */
    public String f59093d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59094e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59095f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59096g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59097h = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f59099j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59100k = "";

    @Override // ql3.a
    public int g() {
        return 16634;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59093d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59094e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59095f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59096g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59097h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59098i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59099j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59100k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f59093d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59094e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59095f);
        stringBuffer.append("\r\nIsFirstHit:");
        stringBuffer.append(this.f59096g);
        stringBuffer.append("\r\nReportId:");
        stringBuffer.append(this.f59097h);
        stringBuffer.append("\r\nPackageType:");
        stringBuffer.append(this.f59098i);
        stringBuffer.append("\r\nModuleName:");
        stringBuffer.append(this.f59099j);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59100k);
        return stringBuffer.toString();
    }
}
