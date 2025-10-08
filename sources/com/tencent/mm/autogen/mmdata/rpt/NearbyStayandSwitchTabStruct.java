package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class NearbyStayandSwitchTabStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56739f;

    /* renamed from: g, reason: collision with root package name */
    public long f56740g;

    /* renamed from: h, reason: collision with root package name */
    public long f56741h;

    /* renamed from: k, reason: collision with root package name */
    public long f56744k;

    /* renamed from: d, reason: collision with root package name */
    public String f56737d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56738e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56742i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56743j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56745l = "";

    @Override // ql3.a
    public int g() {
        return 21835;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56737d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56738e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56739f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56740g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56741h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56742i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56743j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56744k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56745l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f56737d);
        stringBuffer.append("\r\nPageName:");
        stringBuffer.append(this.f56738e);
        stringBuffer.append("\r\nStayTimeMs:");
        stringBuffer.append(this.f56739f);
        stringBuffer.append("\r\nEnterTimeMs:");
        stringBuffer.append(this.f56740g);
        stringBuffer.append("\r\nExitTimeMs:");
        stringBuffer.append(this.f56741h);
        stringBuffer.append("\r\nClickTabContextID:");
        stringBuffer.append(this.f56742i);
        stringBuffer.append("\r\nSid:");
        stringBuffer.append(this.f56743j);
        stringBuffer.append("\r\nreportType:");
        stringBuffer.append(this.f56744k);
        stringBuffer.append("\r\nContextID:");
        stringBuffer.append(this.f56745l);
        return stringBuffer.toString();
    }
}
