package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WechatAppLaunchLocationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60062d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60063e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f60064f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f60065g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60066h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60067i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60068j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60069k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f60070l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f60071m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f60072n = 0;

    @Override // ql3.a
    public int g() {
        return 32596;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60062d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60063e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60064f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60065g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60066h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60067i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60068j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60069k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60070l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60071m);
        stringBuffer.append(",");
        stringBuffer.append(this.f60072n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f60062d);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f60063e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f60064f);
        stringBuffer.append("\r\nlongitude:");
        stringBuffer.append(this.f60065g);
        stringBuffer.append("\r\nlatitude:");
        stringBuffer.append(this.f60066h);
        stringBuffer.append("\r\naccuracy:");
        stringBuffer.append(this.f60067i);
        stringBuffer.append("\r\nspeed:");
        stringBuffer.append(this.f60068j);
        stringBuffer.append("\r\naltitude:");
        stringBuffer.append(this.f60069k);
        stringBuffer.append("\r\nverticalAccuracy:");
        stringBuffer.append(this.f60070l);
        stringBuffer.append("\r\nhorizontalAccuracy:");
        stringBuffer.append(this.f60071m);
        stringBuffer.append("\r\ncacheTime:");
        stringBuffer.append(this.f60072n);
        return stringBuffer.toString();
    }
}
