package com.tencent.mm.autogen.mmdata.rpt;

import fl.w0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityWebviewInitStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public w0 f59924g;

    /* renamed from: d, reason: collision with root package name */
    public String f59921d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59922e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59923f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59925h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59926i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59927j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59928k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59929l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59930m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59931n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59932o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f59933p = "";

    @Override // ql3.a
    public int g() {
        return 15813;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59921d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59922e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59923f);
        stringBuffer.append(",");
        w0 w0Var = this.f59924g;
        stringBuffer.append(w0Var != null ? w0Var.f230977d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59925h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59926i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59927j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59928k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59929l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59930m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59931n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59932o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59933p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59921d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59922e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59923f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59924g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59925h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59926i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59927j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59928k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59929l);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59930m);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59931n);
        stringBuffer.append("\r\nengineVersion:");
        stringBuffer.append(this.f59932o);
        stringBuffer.append("\r\nengineVersionStr:");
        stringBuffer.append(this.f59933p);
        return stringBuffer.toString();
    }
}
