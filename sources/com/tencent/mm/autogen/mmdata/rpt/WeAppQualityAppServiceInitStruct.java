package com.tencent.mm.autogen.mmdata.rpt;

import fl.s;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAppServiceInitStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public s f59502g;

    /* renamed from: d, reason: collision with root package name */
    public String f59499d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59500e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59501f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59503h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59504i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59505j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59506k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59507l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59508m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59509n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59510o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f59511p = "";

    @Override // ql3.a
    public int g() {
        return 15814;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59499d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59500e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59501f);
        stringBuffer.append(",");
        s sVar = this.f59502g;
        stringBuffer.append(sVar != null ? sVar.f230936d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59503h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59504i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59505j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59506k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59507l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59508m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59509n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59510o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59511p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59499d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59500e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59501f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59502g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59503h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59504i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59505j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59506k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59507l);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59508m);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59509n);
        stringBuffer.append("\r\nisGame:");
        stringBuffer.append(this.f59510o);
        stringBuffer.append("\r\nengineVersion:");
        stringBuffer.append(this.f59511p);
        return stringBuffer.toString();
    }
}
