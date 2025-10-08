package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLivePreWarmStartReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54480e;

    /* renamed from: f, reason: collision with root package name */
    public int f54481f;

    /* renamed from: i, reason: collision with root package name */
    public int f54484i;

    /* renamed from: j, reason: collision with root package name */
    public int f54485j;

    /* renamed from: o, reason: collision with root package name */
    public long f54490o;

    /* renamed from: d, reason: collision with root package name */
    public String f54479d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54482g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54483h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54486k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54487l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54488m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54489n = "";

    @Override // ql3.a
    public int g() {
        return 21248;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54479d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54480e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54481f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54482g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54483h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54484i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54485j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54486k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54487l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54488m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54489n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54490o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appuin:");
        stringBuffer.append(this.f54479d);
        stringBuffer.append("\r\nappversion:");
        stringBuffer.append(this.f54480e);
        stringBuffer.append("\r\napptype:");
        stringBuffer.append(this.f54481f);
        stringBuffer.append("\r\nnetworktype:");
        stringBuffer.append(this.f54482g);
        stringBuffer.append("\r\nprewarmpath:");
        stringBuffer.append(this.f54483h);
        stringBuffer.append("\r\nispresend:");
        stringBuffer.append(this.f54484i);
        stringBuffer.append("\r\nispreload:");
        stringBuffer.append(this.f54485j);
        stringBuffer.append("\r\nliveid:");
        stringBuffer.append(this.f54486k);
        stringBuffer.append("\r\nfinderid:");
        stringBuffer.append(this.f54487l);
        stringBuffer.append("\r\nshopwindowid:");
        stringBuffer.append(this.f54488m);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f54489n);
        stringBuffer.append("\r\neventtime:");
        stringBuffer.append(this.f54490o);
        return stringBuffer.toString();
    }
}
