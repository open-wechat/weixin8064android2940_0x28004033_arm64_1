package com.tencent.mm.autogen.mmdata.rpt;

import fl.q0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemProcessReadyStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public q0 f59876g;

    /* renamed from: d, reason: collision with root package name */
    public String f59873d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59874e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59875f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59877h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59878i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59879j = 0;

    @Override // ql3.a
    public int g() {
        return 15853;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59873d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59874e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59875f);
        stringBuffer.append(",");
        q0 q0Var = this.f59876g;
        stringBuffer.append(q0Var != null ? q0Var.f230921d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59877h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59878i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59879j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59873d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59874e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59875f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59876g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59877h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59878i);
        stringBuffer.append("\r\nWaitingTimeMs:");
        stringBuffer.append(this.f59879j);
        return stringBuffer.toString();
    }
}
