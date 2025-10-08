package com.tencent.mm.autogen.mmdata.rpt;

import fl.y0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityWebviewUsageStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public y0 f59956g;

    /* renamed from: d, reason: collision with root package name */
    public String f59953d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59954e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59955f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59957h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59958i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59959j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59960k = 0;

    @Override // ql3.a
    public int g() {
        return 16368;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59953d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59954e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59955f);
        stringBuffer.append(",");
        y0 y0Var = this.f59956g;
        stringBuffer.append(y0Var != null ? y0Var.f230997d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59957h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59958i);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f59959j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59960k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59953d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59954e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59955f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59956g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59957h);
        stringBuffer.append("\r\nCostTimeMs:0\r\nScene:");
        stringBuffer.append(this.f59958i);
        stringBuffer.append("\r\nStartTimeStampMs:0\r\nEndTimeStampMs:0\r\nisPreload:");
        stringBuffer.append(this.f59959j);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59960k);
        return stringBuffer.toString();
    }
}
