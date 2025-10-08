package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class AndroidFinderLivePostReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52394d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52395e = "";

    @Override // ql3.a
    public int g() {
        return 30986;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52394d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52395e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f52394d);
        stringBuffer.append("\r\nActionData:");
        stringBuffer.append(this.f52395e);
        return stringBuffer.toString();
    }

    public AndroidFinderLivePostReportStruct p(String str) {
        this.f52394d = b("Action", str, true);
        return this;
    }

    public AndroidFinderLivePostReportStruct q(String str) {
        this.f52395e = b("ActionData", str, true);
        return this;
    }
}
