package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class TeenModeAuthStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58150d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58151e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58152f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58153g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58154h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f58155i = "";

    @Override // ql3.a
    public int g() {
        return 24416;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58150d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58151e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58152f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58153g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58154h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58155i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f58150d);
        stringBuffer.append("\r\nuserrole:");
        stringBuffer.append(this.f58151e);
        stringBuffer.append("\r\nrequestType:");
        stringBuffer.append(this.f58152f);
        stringBuffer.append("\r\nrequestID:");
        stringBuffer.append(this.f58153g);
        stringBuffer.append("\r\nrequestResource:");
        stringBuffer.append(this.f58154h);
        stringBuffer.append("\r\nrequestResourceExtra:");
        stringBuffer.append(this.f58155i);
        return stringBuffer.toString();
    }
}
