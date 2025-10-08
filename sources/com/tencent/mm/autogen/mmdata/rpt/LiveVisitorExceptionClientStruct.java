package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class LiveVisitorExceptionClientStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55853e;

    /* renamed from: g, reason: collision with root package name */
    public long f55855g;

    /* renamed from: h, reason: collision with root package name */
    public long f55856h;

    /* renamed from: i, reason: collision with root package name */
    public long f55857i;

    /* renamed from: j, reason: collision with root package name */
    public long f55858j;

    /* renamed from: k, reason: collision with root package name */
    public long f55859k;

    /* renamed from: l, reason: collision with root package name */
    public long f55860l;

    /* renamed from: d, reason: collision with root package name */
    public String f55852d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55854f = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55861m = "";

    @Override // ql3.a
    public int g() {
        return 21505;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55852d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55853e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55854f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55855g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55856h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55857i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55858j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55859k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55860l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55861m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("moduleName:");
        stringBuffer.append(this.f55852d);
        stringBuffer.append("\r\neventCode:");
        stringBuffer.append(this.f55853e);
        stringBuffer.append("\r\neventMsg:");
        stringBuffer.append(this.f55854f);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f55855g);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55856h);
        stringBuffer.append("\r\nmode:");
        stringBuffer.append(this.f55857i);
        stringBuffer.append("\r\nanchorSEITimestamp:");
        stringBuffer.append(this.f55858j);
        stringBuffer.append("\r\naudienceSEITimestamp:");
        stringBuffer.append(this.f55859k);
        stringBuffer.append("\r\nsdkliveid:");
        stringBuffer.append(this.f55860l);
        stringBuffer.append("\r\nfinderName:");
        stringBuffer.append(this.f55861m);
        return stringBuffer.toString();
    }
}
