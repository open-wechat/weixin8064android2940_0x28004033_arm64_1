package com.tencent.mm.autogen.mmdata.rpt;

import fl.x0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityWebviewReadyStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public x0 f59937g;

    /* renamed from: s, reason: collision with root package name */
    public long f59949s;

    /* renamed from: u, reason: collision with root package name */
    public long f59951u;

    /* renamed from: v, reason: collision with root package name */
    public long f59952v;

    /* renamed from: d, reason: collision with root package name */
    public String f59934d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59935e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59936f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59938h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59939i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59940j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59941k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59942l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59943m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59944n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59945o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f59946p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f59947q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f59948r = 0;

    /* renamed from: t, reason: collision with root package name */
    public String f59950t = "";

    @Override // ql3.a
    public int g() {
        return 16011;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59934d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59935e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59936f);
        stringBuffer.append(",");
        x0 x0Var = this.f59937g;
        stringBuffer.append(x0Var != null ? x0Var.f230987d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59938h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59939i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59940j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59941k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59942l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59943m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59944n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59945o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59946p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59947q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59948r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59949s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59950t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59951u);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59952v);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59934d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59935e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59936f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59937g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59938h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59939i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59940j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59941k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59942l);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59943m);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59944n);
        stringBuffer.append("\r\nisPreloadPageFrame:");
        stringBuffer.append(this.f59945o);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59946p);
        stringBuffer.append("\r\ninitProcess:");
        stringBuffer.append(this.f59947q);
        stringBuffer.append("\r\nisFirstPageRenderingCacheAccepted:");
        stringBuffer.append(this.f59948r);
        stringBuffer.append("\r\nrunningState:");
        stringBuffer.append(this.f59949s);
        stringBuffer.append("\r\nSceneNote:");
        stringBuffer.append(this.f59950t);
        stringBuffer.append("\r\nEngineType:");
        stringBuffer.append(this.f59951u);
        stringBuffer.append("\r\nExptIOSUseByteCode:0\r\nwebviewType:");
        stringBuffer.append(this.f59952v);
        return stringBuffer.toString();
    }
}
