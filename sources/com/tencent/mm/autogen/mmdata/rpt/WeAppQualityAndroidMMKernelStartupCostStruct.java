package com.tencent.mm.autogen.mmdata.rpt;

import fl.n;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAndroidMMKernelStartupCostStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public n f59453g;

    /* renamed from: d, reason: collision with root package name */
    public String f59450d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59451e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59452f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59454h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59455i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59456j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59457k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59458l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59459m = 0;

    @Override // ql3.a
    public int g() {
        return 16900;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59450d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59451e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59452f);
        stringBuffer.append(",");
        n nVar = this.f59453g;
        stringBuffer.append(nVar != null ? nVar.f230886d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59454h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59455i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59456j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59457k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59458l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59459m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59450d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59451e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59452f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59453g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59454h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59455i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59456j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59457k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59458l);
        stringBuffer.append("\r\nBootstepType:");
        stringBuffer.append(this.f59459m);
        return stringBuffer.toString();
    }
}
