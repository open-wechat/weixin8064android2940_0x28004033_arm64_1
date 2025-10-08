package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class ring_history_logStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60240d;

    /* renamed from: e, reason: collision with root package name */
    public String f60241e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f60242f;

    @Override // ql3.a
    public int g() {
        return 25858;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60240d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60241e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60242f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f60240d);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f60241e);
        stringBuffer.append("\r\nfeedtype:");
        stringBuffer.append(this.f60242f);
        return stringBuffer.toString();
    }
}
