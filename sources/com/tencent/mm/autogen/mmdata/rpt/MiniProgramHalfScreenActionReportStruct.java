package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class MiniProgramHalfScreenActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56324d;

    /* renamed from: e, reason: collision with root package name */
    public int f56325e;

    /* renamed from: f, reason: collision with root package name */
    public int f56326f;

    /* renamed from: g, reason: collision with root package name */
    public int f56327g;

    /* renamed from: h, reason: collision with root package name */
    public String f56328h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56329i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56330j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56331k = "";

    @Override // ql3.a
    public int g() {
        return 36142;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56324d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56325e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56326f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56327g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56328h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56329i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56330j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56331k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56324d);
        stringBuffer.append("\r\nMode:");
        stringBuffer.append(this.f56325e);
        stringBuffer.append("\r\nExpandButtonEnable:");
        stringBuffer.append(this.f56326f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56327g);
        stringBuffer.append("\r\nFromAppId:");
        stringBuffer.append(this.f56328h);
        stringBuffer.append("\r\nFromSessionId:");
        stringBuffer.append(this.f56329i);
        stringBuffer.append("\r\nTargetAppId:");
        stringBuffer.append(this.f56330j);
        stringBuffer.append("\r\nTargetSessionId:");
        stringBuffer.append(this.f56331k);
        return stringBuffer.toString();
    }
}
