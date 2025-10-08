package com.tencent.mm.autogen.mmdata.rpt;

import fl.a1;
import fl.b1;
import fl.c1;
import fl.d1;
import fl.z0;
import ql3.a;

/* loaded from: classes7.dex */
public final class WxaUpdatableMsgReportStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public b1 f60149i;

    /* renamed from: j, reason: collision with root package name */
    public a1 f60150j;

    /* renamed from: m, reason: collision with root package name */
    public c1 f60153m;

    /* renamed from: n, reason: collision with root package name */
    public d1 f60154n;

    /* renamed from: o, reason: collision with root package name */
    public z0 f60155o;

    /* renamed from: d, reason: collision with root package name */
    public String f60144d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60145e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f60146f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f60147g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60148h = "";

    /* renamed from: k, reason: collision with root package name */
    public long f60151k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f60152l = "";

    @Override // ql3.a
    public int g() {
        return 16024;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60144d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60145e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60146f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60147g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60148h);
        stringBuffer.append(",");
        b1 b1Var = this.f60149i;
        stringBuffer.append(b1Var != null ? b1Var.f230770d : -1);
        stringBuffer.append(",");
        a1 a1Var = this.f60150j;
        stringBuffer.append(a1Var != null ? a1Var.f230756d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f60151k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60152l);
        stringBuffer.append(",");
        c1 c1Var = this.f60153m;
        stringBuffer.append(c1Var != null ? c1Var.f230782d : -1);
        stringBuffer.append(",");
        d1 d1Var = this.f60154n;
        stringBuffer.append(d1Var != null ? d1Var.f230795d : -1);
        stringBuffer.append(",");
        z0 z0Var = this.f60155o;
        stringBuffer.append(z0Var != null ? z0Var.f231011d : -1);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f60144d);
        stringBuffer.append("\r\nPageId:");
        stringBuffer.append(this.f60145e);
        stringBuffer.append("\r\nActionTimeStampMs:");
        stringBuffer.append(this.f60146f);
        stringBuffer.append("\r\nShareTicket:");
        stringBuffer.append(this.f60147g);
        stringBuffer.append("\r\nChattingId:");
        stringBuffer.append(this.f60148h);
        stringBuffer.append("\r\nIsGroupChatting:");
        stringBuffer.append(this.f60149i);
        stringBuffer.append("\r\nEventId:");
        stringBuffer.append(this.f60150j);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f60151k);
        stringBuffer.append("\r\nSceneNote:");
        stringBuffer.append(this.f60152l);
        stringBuffer.append("\r\nMsgState:");
        stringBuffer.append(this.f60153m);
        stringBuffer.append("\r\nSubScribeState:");
        stringBuffer.append(this.f60154n);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f60155o);
        return stringBuffer.toString();
    }
}
