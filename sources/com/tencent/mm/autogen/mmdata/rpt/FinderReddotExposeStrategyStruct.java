package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderReddotExposeStrategyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54923d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54924e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f54925f;

    /* renamed from: g, reason: collision with root package name */
    public int f54926g;

    /* renamed from: h, reason: collision with root package name */
    public int f54927h;

    /* renamed from: i, reason: collision with root package name */
    public int f54928i;

    /* renamed from: j, reason: collision with root package name */
    public long f54929j;

    /* renamed from: k, reason: collision with root package name */
    public long f54930k;

    @Override // ql3.a
    public int g() {
        return 23303;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54923d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54924e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54925f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54926g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54927h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54928i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54929j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54930k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TipsId:");
        stringBuffer.append(this.f54923d);
        stringBuffer.append("\r\nPath:");
        stringBuffer.append(this.f54924e);
        stringBuffer.append("\r\nExposeCountLimit:");
        stringBuffer.append(this.f54925f);
        stringBuffer.append("\r\nExposeLimitStrategy:");
        stringBuffer.append(this.f54926g);
        stringBuffer.append("\r\nExposeCount:");
        stringBuffer.append(this.f54927h);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f54928i);
        stringBuffer.append("\r\nColdTime:");
        stringBuffer.append(this.f54929j);
        stringBuffer.append("\r\nActionMs:");
        stringBuffer.append(this.f54930k);
        return stringBuffer.toString();
    }
}
