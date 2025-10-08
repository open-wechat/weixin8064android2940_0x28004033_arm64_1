package com.tencent.mm.autogen.mmdata.rpt;

import fl.r;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAndroidWebViewPreInitCostStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public r f59492g;

    /* renamed from: d, reason: collision with root package name */
    public String f59489d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59490e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59491f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59493h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59494i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59495j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59496k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59497l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59498m = 0;

    @Override // ql3.a
    public int g() {
        return 16899;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59489d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59490e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59491f);
        stringBuffer.append(",");
        r rVar = this.f59492g;
        stringBuffer.append(rVar != null ? rVar.f230926d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59493h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59494i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59495j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59496k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59497l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59498m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59489d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59490e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59491f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59492g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59493h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59494i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59495j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59496k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59497l);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59498m);
        return stringBuffer.toString();
    }
}
