package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StorySinglePreviewReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58041d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58042e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58043f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58044g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58045h = "";

    @Override // ql3.a
    public int g() {
        return 16763;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58041d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58042e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58043f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58044g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58045h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PreviewEnterScene:");
        stringBuffer.append(this.f58041d);
        stringBuffer.append("\r\nProfileSource:");
        stringBuffer.append(this.f58042e);
        stringBuffer.append("\r\nEnterTime:");
        stringBuffer.append(this.f58043f);
        stringBuffer.append("\r\nStoryOwnerUserName:");
        stringBuffer.append(this.f58044g);
        stringBuffer.append("\r\nStoryTid:");
        stringBuffer.append(this.f58045h);
        return stringBuffer.toString();
    }
}
