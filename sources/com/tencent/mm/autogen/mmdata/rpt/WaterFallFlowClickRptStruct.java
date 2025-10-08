package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class WaterFallFlowClickRptStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f59286f;

    /* renamed from: g, reason: collision with root package name */
    public long f59287g;

    /* renamed from: h, reason: collision with root package name */
    public long f59288h;

    /* renamed from: k, reason: collision with root package name */
    public int f59291k;

    /* renamed from: l, reason: collision with root package name */
    public int f59292l;

    /* renamed from: p, reason: collision with root package name */
    public int f59296p;

    /* renamed from: d, reason: collision with root package name */
    public String f59284d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59285e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59289i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59290j = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59293m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f59294n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f59295o = "";

    @Override // ql3.a
    public int g() {
        return 19945;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59284d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59285e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59286f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59287g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59288h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59289i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59290j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59291k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59292l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59293m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59294n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59295o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59296p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f59284d);
        stringBuffer.append("\r\nClickFeedId:");
        stringBuffer.append(this.f59285e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59286f);
        stringBuffer.append("\r\nUpdataTimeMs:");
        stringBuffer.append(this.f59287g);
        stringBuffer.append("\r\nClickTimeMs:");
        stringBuffer.append(this.f59288h);
        stringBuffer.append("\r\nItemExposureAreaWeigth:");
        stringBuffer.append(this.f59289i);
        stringBuffer.append("\r\nScreenExposureAreaWeigth:");
        stringBuffer.append(this.f59290j);
        stringBuffer.append("\r\nItemDirection:");
        stringBuffer.append(this.f59291k);
        stringBuffer.append("\r\nItemIndex:");
        stringBuffer.append(this.f59292l);
        stringBuffer.append("\r\nShotScreenJson:");
        stringBuffer.append(this.f59293m);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f59294n);
        stringBuffer.append("\r\nItemBufffer:");
        stringBuffer.append(this.f59295o);
        stringBuffer.append("\r\nItemArrayIndex:");
        stringBuffer.append(this.f59296p);
        return stringBuffer.toString();
    }
}
