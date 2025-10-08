package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityPackageReuseStruct extends a {

    /* renamed from: k, reason: collision with root package name */
    public long f59699k;

    /* renamed from: l, reason: collision with root package name */
    public long f59700l;

    /* renamed from: d, reason: collision with root package name */
    public String f59692d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59693e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59694f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59695g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59696h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59697i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59698j = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59701m = "";

    @Override // ql3.a
    public int g() {
        return 22832;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59692d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59693e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59694f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59695g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59696h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59697i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59698j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59699k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59700l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59701m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59692d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59693e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59694f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59695g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59696h);
        stringBuffer.append("\r\nmd5:");
        stringBuffer.append(this.f59697i);
        stringBuffer.append("\r\nmoduleName:");
        stringBuffer.append(this.f59698j);
        stringBuffer.append("\r\npackageType:");
        stringBuffer.append(this.f59699k);
        stringBuffer.append("\r\nreuse_type:");
        stringBuffer.append(this.f59700l);
        stringBuffer.append("\r\nresue_reason:");
        stringBuffer.append(this.f59701m);
        return stringBuffer.toString();
    }
}
