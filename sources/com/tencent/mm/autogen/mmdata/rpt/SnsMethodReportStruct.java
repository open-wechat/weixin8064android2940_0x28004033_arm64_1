package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsMethodReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57694d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57695e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f57696f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f57697g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f57698h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f57699i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f57700j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f57701k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f57702l = -1;

    /* renamed from: m, reason: collision with root package name */
    public final int f57703m = -1;

    @Override // ql3.a
    public int g() {
        return 26080;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57694d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57695e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57696f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57697g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57698h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57699i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57700j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57701k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57702l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57703m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CpuInfo:");
        stringBuffer.append(this.f57694d);
        stringBuffer.append("\r\nFeedType:");
        stringBuffer.append(this.f57695e);
        stringBuffer.append("\r\nCreateViewCost:");
        stringBuffer.append(this.f57696f);
        stringBuffer.append("\r\nFillContentCost:");
        stringBuffer.append(this.f57697g);
        stringBuffer.append("\r\nReuse:");
        stringBuffer.append(this.f57698h);
        stringBuffer.append("\r\nGetViewCost:");
        stringBuffer.append(this.f57699i);
        stringBuffer.append("\r\nSystemFps:");
        stringBuffer.append(this.f57700j);
        stringBuffer.append("\r\nIsAd:");
        stringBuffer.append(this.f57701k);
        stringBuffer.append("\r\nRecyclerView:");
        stringBuffer.append(this.f57702l);
        stringBuffer.append("\r\nSwitchThreadCost:");
        stringBuffer.append(this.f57703m);
        return stringBuffer.toString();
    }
}
