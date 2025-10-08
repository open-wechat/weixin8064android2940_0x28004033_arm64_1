package com.tencent.mm.autogen.mmdata.rpt;

import fl.n0;
import fl.o0;
import fl.p0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemLaunchCGIStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public n0 f59860g;

    /* renamed from: m, reason: collision with root package name */
    public p0 f59866m;

    /* renamed from: n, reason: collision with root package name */
    public o0 f59867n;

    /* renamed from: d, reason: collision with root package name */
    public String f59857d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59858e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59859f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59861h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59862i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59863j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59864k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59865l = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59868o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59869p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f59870q = "";

    /* renamed from: r, reason: collision with root package name */
    public long f59871r = 0;

    /* renamed from: s, reason: collision with root package name */
    public String f59872s = "";

    @Override // ql3.a
    public int g() {
        return 15765;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59857d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59858e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59859f);
        stringBuffer.append(",");
        n0 n0Var = this.f59860g;
        stringBuffer.append(n0Var != null ? n0Var.f230891d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59861h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59862i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59863j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59864k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59865l);
        stringBuffer.append(",");
        p0 p0Var = this.f59866m;
        stringBuffer.append(p0Var != null ? p0Var.f230911d : -1);
        stringBuffer.append(",");
        o0 o0Var = this.f59867n;
        stringBuffer.append(o0Var != null ? o0Var.f230900d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59868o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59869p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59870q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59871r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59872s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59857d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59858e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59859f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59860g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59861h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59862i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59863j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59864k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59865l);
        stringBuffer.append("\r\nRet:");
        stringBuffer.append(this.f59866m);
        stringBuffer.append("\r\nIsSync:");
        stringBuffer.append(this.f59867n);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59868o);
        stringBuffer.append("\r\nIsNormalOpen:");
        stringBuffer.append(this.f59869p);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f59870q);
        stringBuffer.append("\r\nisParallel:");
        stringBuffer.append(this.f59871r);
        stringBuffer.append("\r\nNetworkTypeStr:");
        stringBuffer.append(this.f59872s);
        return stringBuffer.toString();
    }
}
