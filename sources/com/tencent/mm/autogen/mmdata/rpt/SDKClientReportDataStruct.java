package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes12.dex */
public final class SDKClientReportDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57196d;

    /* renamed from: f, reason: collision with root package name */
    public long f57198f;

    /* renamed from: g, reason: collision with root package name */
    public long f57199g;

    /* renamed from: h, reason: collision with root package name */
    public long f57200h;

    /* renamed from: o, reason: collision with root package name */
    public long f57207o;

    /* renamed from: p, reason: collision with root package name */
    public long f57208p;

    /* renamed from: e, reason: collision with root package name */
    public String f57197e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57201i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57202j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57203k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57204l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f57205m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f57206n = "";

    /* renamed from: q, reason: collision with root package name */
    public String f57209q = "";

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57196d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57197e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57198f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57199g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57200h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57201i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57202j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57203k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57204l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57205m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57206n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57207o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57208p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57209q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BusinessID:");
        stringBuffer.append(this.f57196d);
        stringBuffer.append("\r\nVersion:");
        stringBuffer.append(this.f57197e);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f57198f);
        stringBuffer.append("\r\nUserModFlag:");
        stringBuffer.append(this.f57199g);
        stringBuffer.append("\r\nReportSDKItemType:");
        stringBuffer.append(this.f57200h);
        stringBuffer.append("\r\nReportSDKItemID:");
        stringBuffer.append(this.f57201i);
        stringBuffer.append("\r\nSDKSessionID:");
        stringBuffer.append(this.f57202j);
        stringBuffer.append("\r\nCurPageJson:");
        stringBuffer.append(this.f57203k);
        stringBuffer.append("\r\nRefPageJson:");
        stringBuffer.append(this.f57204l);
        stringBuffer.append("\r\nSourcePageJson:");
        stringBuffer.append(this.f57205m);
        stringBuffer.append("\r\nEventID:");
        stringBuffer.append(this.f57206n);
        stringBuffer.append("\r\nEventServerTimeMs:");
        stringBuffer.append(this.f57207o);
        stringBuffer.append("\r\nEventClientTimeMs:");
        stringBuffer.append(this.f57208p);
        stringBuffer.append("\r\nEventDataJson:");
        stringBuffer.append(this.f57209q);
        return stringBuffer.toString();
    }
}
