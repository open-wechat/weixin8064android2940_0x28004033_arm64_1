package com.tencent.mm.autogen.mmdata.rpt;

import fl.g0;
import fl.h0;
import fl.i0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemContactCGIStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public g0 f59819g;

    /* renamed from: m, reason: collision with root package name */
    public i0 f59825m;

    /* renamed from: n, reason: collision with root package name */
    public h0 f59826n;

    /* renamed from: d, reason: collision with root package name */
    public String f59816d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59817e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59818f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59820h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59821i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59822j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59823k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59824l = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59827o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f59828p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f59829q = "";

    @Override // ql3.a
    public int g() {
        return 15764;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59816d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59817e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59818f);
        stringBuffer.append(",");
        g0 g0Var = this.f59819g;
        stringBuffer.append(g0Var != null ? g0Var.f230823d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59820h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59821i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59822j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59823k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59824l);
        stringBuffer.append(",");
        i0 i0Var = this.f59825m;
        stringBuffer.append(i0Var != null ? i0Var.f230841d : -1);
        stringBuffer.append(",");
        h0 h0Var = this.f59826n;
        stringBuffer.append(h0Var != null ? h0Var.f230832d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59827o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59828p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59829q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59816d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59817e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59818f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59819g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59820h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59821i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59822j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59823k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59824l);
        stringBuffer.append("\r\nRet:");
        stringBuffer.append(this.f59825m);
        stringBuffer.append("\r\nIsSync:");
        stringBuffer.append(this.f59826n);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59827o);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f59828p);
        stringBuffer.append("\r\nNetworkTypeStr:");
        stringBuffer.append(this.f59829q);
        return stringBuffer.toString();
    }
}
