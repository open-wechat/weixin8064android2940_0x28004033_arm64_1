package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderStreamTrackStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55033d;

    /* renamed from: j, reason: collision with root package name */
    public long f55039j;

    /* renamed from: e, reason: collision with root package name */
    public long f55034e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f55035f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55036g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f55037h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f55038i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55040k = "";

    /* renamed from: l, reason: collision with root package name */
    public long f55041l = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f55042m = -1;

    @Override // ql3.a
    public int g() {
        return 22138;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55033d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55034e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55035f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55036g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55037h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55038i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55039j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55040k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55041l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55042m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("innerversion:");
        stringBuffer.append(this.f55033d);
        stringBuffer.append("\r\nactionCode:");
        stringBuffer.append(this.f55034e);
        stringBuffer.append("\r\nactionName:");
        stringBuffer.append(this.f55035f);
        stringBuffer.append("\r\nactionExt:");
        stringBuffer.append(this.f55036g);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f55037h);
        stringBuffer.append("\r\nresultExt:");
        stringBuffer.append(this.f55038i);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f55039j);
        stringBuffer.append("\r\nsnn:");
        stringBuffer.append(this.f55040k);
        stringBuffer.append("\r\ncost:");
        stringBuffer.append(this.f55041l);
        stringBuffer.append("\r\nactionTime:");
        stringBuffer.append(this.f55042m);
        return stringBuffer.toString();
    }
}
