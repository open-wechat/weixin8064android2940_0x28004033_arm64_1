package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppCapsuleMutationReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59318d;

    /* renamed from: e, reason: collision with root package name */
    public long f59319e;

    /* renamed from: f, reason: collision with root package name */
    public long f59320f;

    /* renamed from: g, reason: collision with root package name */
    public String f59321g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59322h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59323i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59324j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f59325k;

    @Override // ql3.a
    public int g() {
        return 31623;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59318d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59319e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59320f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59321g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59322h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59323i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59324j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59325k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f59318d);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59319e);
        stringBuffer.append("\r\ncoexist_type:");
        stringBuffer.append(this.f59320f);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f59321g);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59322h);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f59323i);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f59324j);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f59325k);
        return stringBuffer.toString();
    }
}
