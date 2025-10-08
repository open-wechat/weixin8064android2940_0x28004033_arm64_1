package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAAppTaskUpdateResultAfterVersionFallBackStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58957d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58958e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58959f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58960g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58961h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58962i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f58963j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f58964k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f58965l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f58966m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f58967n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f58968o = 0;

    @Override // ql3.a
    public int g() {
        return 20579;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58957d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58958e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58959f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58960g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58961h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58962i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58963j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58964k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58965l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58966m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58967n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58968o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Appid:");
        stringBuffer.append(this.f58957d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f58958e);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f58959f);
        stringBuffer.append("\r\nOpenScene:");
        stringBuffer.append(this.f58960g);
        stringBuffer.append("\r\nTargetAppVersion:");
        stringBuffer.append(this.f58961h);
        stringBuffer.append("\r\nLocalAppVersion:");
        stringBuffer.append(this.f58962i);
        stringBuffer.append("\r\nUpdateResult:");
        stringBuffer.append(this.f58963j);
        stringBuffer.append("\r\nUpdateCostTimeInMs:");
        stringBuffer.append(this.f58964k);
        stringBuffer.append("\r\nFallbackWaitTimeInMs:");
        stringBuffer.append(this.f58965l);
        stringBuffer.append("\r\nNetType:");
        stringBuffer.append(this.f58966m);
        stringBuffer.append("\r\nIsWeakNet:");
        stringBuffer.append(this.f58967n);
        stringBuffer.append("\r\nFallbackScene:");
        stringBuffer.append(this.f58968o);
        return stringBuffer.toString();
    }
}
