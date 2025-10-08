package com.tencent.mm.autogen.mmdata.rpt;

import fl.c0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityRuntimeStateStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public c0 f59742g;

    /* renamed from: d, reason: collision with root package name */
    public String f59739d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59740e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59741f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59743h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59744i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59745j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59746k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f59747l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f59748m = 0;

    @Override // ql3.a
    public int g() {
        return 18032;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59739d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59740e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59741f);
        stringBuffer.append(",");
        c0 c0Var = this.f59742g;
        stringBuffer.append(c0Var != null ? c0Var.f230777d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59743h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59744i);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f59745j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59746k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59747l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59748m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59739d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59740e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59741f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59742g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59743h);
        stringBuffer.append("\r\nCostTimeMs:0\r\nScene:");
        stringBuffer.append(this.f59744i);
        stringBuffer.append("\r\nStartTimeStampMs:0\r\nEndTimeStampMs:0\r\nprocessNum:");
        stringBuffer.append(this.f59745j);
        stringBuffer.append("\r\nruntimeNum:");
        stringBuffer.append(this.f59746k);
        stringBuffer.append("\r\ndistribution:");
        stringBuffer.append(this.f59747l);
        stringBuffer.append("\r\nmmtoolsAlive:");
        stringBuffer.append(this.f59748m);
        return stringBuffer.toString();
    }
}
