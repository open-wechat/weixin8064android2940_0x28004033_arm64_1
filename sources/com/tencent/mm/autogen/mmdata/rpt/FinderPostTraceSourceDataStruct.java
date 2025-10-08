package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderPostTraceSourceDataStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f54770h;

    /* renamed from: j, reason: collision with root package name */
    public int f54772j;

    /* renamed from: k, reason: collision with root package name */
    public long f54773k;

    /* renamed from: m, reason: collision with root package name */
    public long f54775m;

    /* renamed from: n, reason: collision with root package name */
    public long f54776n;

    /* renamed from: p, reason: collision with root package name */
    public long f54778p;

    /* renamed from: d, reason: collision with root package name */
    public final String f54766d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54767e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54768f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54769g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54771i = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f54774l = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54777o = "";

    /* renamed from: q, reason: collision with root package name */
    public String f54779q = "";

    /* renamed from: r, reason: collision with root package name */
    public final String f54780r = "";

    @Override // ql3.a
    public int g() {
        return 28992;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f54766d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54767e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54768f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54769g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54770h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54771i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54772j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54773k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54774l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54775m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54776n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54777o);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54778p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54779q);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54780r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("WxUin:0\r\nFinderUin:");
        stringBuffer.append(this.f54766d);
        stringBuffer.append("\r\nFinderWxUin:0\r\nWebSessionId:");
        stringBuffer.append(this.f54767e);
        stringBuffer.append("\r\nTraceKey:");
        stringBuffer.append(this.f54768f);
        stringBuffer.append("\r\nCustomKey:");
        stringBuffer.append(this.f54769g);
        stringBuffer.append("\r\nSampleTime:");
        stringBuffer.append(this.f54770h);
        stringBuffer.append("\r\nClientInfo:");
        stringBuffer.append(this.f54771i);
        stringBuffer.append("\r\nRET:");
        stringBuffer.append(this.f54772j);
        stringBuffer.append("\r\nBandWidth:");
        stringBuffer.append(this.f54773k);
        stringBuffer.append("\r\nBuffer:");
        stringBuffer.append(this.f54774l);
        stringBuffer.append("\r\nVideoPlayLength:");
        stringBuffer.append(this.f54775m);
        stringBuffer.append("\r\nVideoFileSize:");
        stringBuffer.append(this.f54776n);
        stringBuffer.append("\r\nRetMsg:");
        stringBuffer.append(this.f54777o);
        stringBuffer.append("\r\nCostTime:0\r\nDeviceSource:0\r\nMediaType:");
        stringBuffer.append(this.f54778p);
        stringBuffer.append("\r\nEffectiveTime:0\r\nFinderUsername:");
        stringBuffer.append(this.f54779q);
        stringBuffer.append("\r\nReportNum:0\r\nUserIp:0\r\nUserIpV6:");
        stringBuffer.append(this.f54780r);
        return stringBuffer.toString();
    }
}
