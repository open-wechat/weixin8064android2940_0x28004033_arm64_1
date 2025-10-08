package com.tencent.mm.autogen.mmdata.rpt;

import fl.h;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppInitLagMonitorStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public h f59374f;

    /* renamed from: n, reason: collision with root package name */
    public long f59382n;

    /* renamed from: d, reason: collision with root package name */
    public String f59372d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59373e = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59375g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59376h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59377i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59378j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59379k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59380l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59381m = "";

    @Override // ql3.a
    public int g() {
        return 27224;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59372d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59373e);
        stringBuffer.append(",");
        h hVar = this.f59374f;
        stringBuffer.append(hVar != null ? hVar.f230828d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59375g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59376h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59377i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59378j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59379k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59380l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59381m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59382n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59372d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59373e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59374f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59375g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59376h);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59377i);
        stringBuffer.append("\r\nProcessName:");
        stringBuffer.append(this.f59378j);
        stringBuffer.append("\r\nThreadName:");
        stringBuffer.append(this.f59379k);
        stringBuffer.append("\r\nStack:");
        stringBuffer.append(this.f59380l);
        stringBuffer.append("\r\nStackID:");
        stringBuffer.append(this.f59381m);
        stringBuffer.append("\r\nLagThreshold:");
        stringBuffer.append(this.f59382n);
        return stringBuffer.toString();
    }
}
