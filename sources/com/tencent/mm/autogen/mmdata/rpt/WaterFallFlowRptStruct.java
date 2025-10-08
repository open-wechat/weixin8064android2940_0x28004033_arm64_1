package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class WaterFallFlowRptStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f59299f;

    /* renamed from: g, reason: collision with root package name */
    public long f59300g;

    /* renamed from: l, reason: collision with root package name */
    public int f59305l;

    /* renamed from: m, reason: collision with root package name */
    public long f59306m;

    /* renamed from: n, reason: collision with root package name */
    public long f59307n;

    /* renamed from: o, reason: collision with root package name */
    public int f59308o;

    /* renamed from: q, reason: collision with root package name */
    public int f59310q;

    /* renamed from: d, reason: collision with root package name */
    public String f59297d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59298e = "";

    /* renamed from: h, reason: collision with root package name */
    public int f59301h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f59302i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59303j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59304k = "";

    /* renamed from: p, reason: collision with root package name */
    public String f59309p = "";

    @Override // ql3.a
    public int g() {
        return 19944;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59297d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59298e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59299f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59300g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59301h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59302i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59303j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59304k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59305l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59306m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59307n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59308o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59309p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59310q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f59297d);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f59298e);
        stringBuffer.append("\r\nStartExposureMs:");
        stringBuffer.append(this.f59299f);
        stringBuffer.append("\r\nEndExposureMs:");
        stringBuffer.append(this.f59300g);
        stringBuffer.append("\r\nDisAppearType:");
        stringBuffer.append(this.f59301h);
        stringBuffer.append("\r\nItemExposureAreaWeigth:");
        stringBuffer.append(this.f59302i);
        stringBuffer.append("\r\nScreenExposureAreaWeigth:");
        stringBuffer.append(this.f59303j);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f59304k);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59305l);
        stringBuffer.append("\r\nUpdataTimeMs:");
        stringBuffer.append(this.f59306m);
        stringBuffer.append("\r\nItemExposureTimeMs:");
        stringBuffer.append(this.f59307n);
        stringBuffer.append("\r\nItemPos:");
        stringBuffer.append(this.f59308o);
        stringBuffer.append("\r\nItemBufffer:");
        stringBuffer.append(this.f59309p);
        stringBuffer.append("\r\nItemArrayIndex:");
        stringBuffer.append(this.f59310q);
        return stringBuffer.toString();
    }
}
