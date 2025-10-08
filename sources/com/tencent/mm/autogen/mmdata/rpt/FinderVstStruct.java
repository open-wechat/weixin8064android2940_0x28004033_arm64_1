package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderVstStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f55249g;

    /* renamed from: i, reason: collision with root package name */
    public long f55251i;

    /* renamed from: d, reason: collision with root package name */
    public String f55246d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55247e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55248f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55250h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55252j = "";

    @Override // ql3.a
    public int g() {
        return 23898;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55246d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55247e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55248f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55249g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55250h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55251i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55252j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f55246d);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f55247e);
        stringBuffer.append("\r\nevent_id:");
        stringBuffer.append(this.f55248f);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f55249g);
        stringBuffer.append("\r\nvst_type:");
        stringBuffer.append(this.f55250h);
        stringBuffer.append("\r\nduration:");
        stringBuffer.append(this.f55251i);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f55252j);
        return stringBuffer.toString();
    }
}
