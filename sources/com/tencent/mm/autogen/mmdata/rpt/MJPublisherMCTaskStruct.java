package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MJPublisherMCTaskStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f55890i;

    /* renamed from: j, reason: collision with root package name */
    public int f55891j;

    /* renamed from: o, reason: collision with root package name */
    public int f55896o;

    /* renamed from: d, reason: collision with root package name */
    public String f55885d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55886e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55887f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55888g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55889h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55892k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55893l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55894m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55895n = "";

    /* renamed from: p, reason: collision with root package name */
    public String f55897p = "";

    @Override // ql3.a
    public int g() {
        return 29913;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55885d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55886e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55887f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55888g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55889h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55890i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55891j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55892k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55893l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55894m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55895n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55896o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55897p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublisherSessionID:");
        stringBuffer.append(this.f55885d);
        stringBuffer.append("\r\nEntryType:");
        stringBuffer.append(this.f55886e);
        stringBuffer.append("\r\nMaasSDKVersion:");
        stringBuffer.append(this.f55887f);
        stringBuffer.append("\r\nTaskID:");
        stringBuffer.append(this.f55888g);
        stringBuffer.append("\r\nTaskName:");
        stringBuffer.append(this.f55889h);
        stringBuffer.append("\r\nBeginTime:");
        stringBuffer.append(this.f55890i);
        stringBuffer.append("\r\nDurationMillis:");
        stringBuffer.append(this.f55891j);
        stringBuffer.append("\r\nEndReason:");
        stringBuffer.append(this.f55892k);
        stringBuffer.append("\r\nAssetOriginType:");
        stringBuffer.append(this.f55893l);
        stringBuffer.append("\r\nDetails:");
        stringBuffer.append(this.f55894m);
        stringBuffer.append("\r\nExtDetails0:");
        stringBuffer.append(this.f55895n);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f55896o);
        stringBuffer.append("\r\nPostId:");
        stringBuffer.append(this.f55897p);
        return stringBuffer.toString();
    }
}
