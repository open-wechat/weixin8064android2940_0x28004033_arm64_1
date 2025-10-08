package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderPickerDataReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54650e;

    /* renamed from: f, reason: collision with root package name */
    public long f54651f;

    /* renamed from: h, reason: collision with root package name */
    public long f54653h;

    /* renamed from: d, reason: collision with root package name */
    public String f54649d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54652g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54654i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54655j = "";

    @Override // ql3.a
    public int g() {
        return 22878;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54649d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54650e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54651f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54652g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54653h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54654i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54655j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54649d);
        stringBuffer.append("\r\npickerScene:");
        stringBuffer.append(this.f54650e);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f54651f);
        stringBuffer.append("\r\neventCode:");
        stringBuffer.append(this.f54652g);
        stringBuffer.append("\r\ntabType:");
        stringBuffer.append(this.f54653h);
        stringBuffer.append("\r\nudfKv:");
        stringBuffer.append(this.f54654i);
        stringBuffer.append("\r\ntimeStampInMs:");
        stringBuffer.append(this.f54655j);
        return stringBuffer.toString();
    }

    public FinderPickerDataReportStruct p(String str) {
        this.f54652g = b("eventCode", str, true);
        return this;
    }

    public FinderPickerDataReportStruct q(String str) {
        this.f54649d = b("sessionid", str, true);
        return this;
    }

    public FinderPickerDataReportStruct r(String str) {
        this.f54655j = b("timeStampInMs", str, true);
        return this;
    }

    public FinderPickerDataReportStruct s(String str) {
        this.f54654i = b("udfKv", str, true);
        return this;
    }
}
