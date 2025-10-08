package com.tencent.mm.autogen.mmdata.rpt;

import fl.j;
import fl.k;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppPluginAutoUpdateStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f59430e;

    /* renamed from: f, reason: collision with root package name */
    public j f59431f;

    /* renamed from: g, reason: collision with root package name */
    public long f59432g;

    /* renamed from: i, reason: collision with root package name */
    public k f59434i;

    /* renamed from: l, reason: collision with root package name */
    public long f59437l;

    /* renamed from: m, reason: collision with root package name */
    public long f59438m;

    /* renamed from: d, reason: collision with root package name */
    public String f59429d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59433h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59435j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59436k = "";

    @Override // ql3.a
    public int g() {
        return 19280;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59429d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59430e);
        stringBuffer.append(",");
        j jVar = this.f59431f;
        stringBuffer.append(jVar != null ? jVar.f230846d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59432g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59433h);
        stringBuffer.append(",0,");
        k kVar = this.f59434i;
        stringBuffer.append(kVar != null ? kVar.f230854d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59435j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59436k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59437l);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59438m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59429d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59430e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59431f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59432g);
        stringBuffer.append("\r\nPluginAppid:");
        stringBuffer.append(this.f59433h);
        stringBuffer.append("\r\nPluginVersion:0\r\nPluginState:");
        stringBuffer.append(this.f59434i);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59435j);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59436k);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59437l);
        stringBuffer.append("\r\nupdateScene:0\r\nupdateResult:");
        stringBuffer.append(this.f59438m);
        return stringBuffer.toString();
    }
}
