package com.tencent.mm.autogen.mmdata.rpt;

import fl.a0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityPageHtmlInjectStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public a0 f59705g;

    /* renamed from: d, reason: collision with root package name */
    public String f59702d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59703e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59704f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59706h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59707i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59708j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59709k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59710l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59711m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f59712n = "";

    /* renamed from: o, reason: collision with root package name */
    public long f59713o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59714p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f59715q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f59716r = "";

    @Override // ql3.a
    public int g() {
        return 16006;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59702d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59703e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59704f);
        stringBuffer.append(",");
        a0 a0Var = this.f59705g;
        stringBuffer.append(a0Var != null ? a0Var.f230750d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59706h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59707i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59708j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59709k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59710l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59711m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59712n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59713o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59714p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59715q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59716r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59702d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59703e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59704f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59705g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59706h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59707i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59708j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59709k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59710l);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59711m);
        stringBuffer.append("\r\nreferrer:");
        stringBuffer.append(this.f59712n);
        stringBuffer.append("\r\nfileSize:");
        stringBuffer.append(this.f59713o);
        stringBuffer.append("\r\nuseCodeCache:");
        stringBuffer.append(this.f59714p);
        stringBuffer.append("\r\nengineType:");
        stringBuffer.append(this.f59715q);
        stringBuffer.append("\r\nengineVersion:");
        stringBuffer.append(this.f59716r);
        return stringBuffer.toString();
    }
}
