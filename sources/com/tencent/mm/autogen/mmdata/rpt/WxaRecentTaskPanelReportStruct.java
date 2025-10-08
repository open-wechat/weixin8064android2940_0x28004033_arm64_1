package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WxaRecentTaskPanelReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f60139f;

    /* renamed from: i, reason: collision with root package name */
    public long f60142i;

    /* renamed from: d, reason: collision with root package name */
    public String f60137d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60138e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60140g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60141h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60143j = "";

    @Override // ql3.a
    public int g() {
        return 35188;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60137d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60138e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60139f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60140g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60141h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60142i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60143j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f60137d);
        stringBuffer.append("\r\nTaskSessionId:");
        stringBuffer.append(this.f60138e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f60139f);
        stringBuffer.append("\r\nActionNote:");
        stringBuffer.append(this.f60140g);
        stringBuffer.append("\r\nActionScene:");
        stringBuffer.append(this.f60141h);
        stringBuffer.append("\r\nActionTime:");
        stringBuffer.append(this.f60142i);
        stringBuffer.append("\r\nExtraData:");
        stringBuffer.append(this.f60143j);
        return stringBuffer.toString();
    }
}
