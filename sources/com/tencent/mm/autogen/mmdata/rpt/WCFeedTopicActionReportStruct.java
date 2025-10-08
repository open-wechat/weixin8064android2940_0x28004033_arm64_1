package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class WCFeedTopicActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59133d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59134e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f59135f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59136g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f59137h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59138i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59139j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f59140k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f59141l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f59142m = 0;

    @Override // ql3.a
    public int g() {
        return 21192;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59133d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59134e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59135f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59136g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59137h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59138i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59139j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59140k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59141l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59142m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionScene:");
        stringBuffer.append(this.f59133d);
        stringBuffer.append("\r\nEnterSource:");
        stringBuffer.append(this.f59134e);
        stringBuffer.append("\r\nFeedAuthorUsername:");
        stringBuffer.append(this.f59135f);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f59136g);
        stringBuffer.append("\r\nFeedAuthorType:");
        stringBuffer.append(this.f59137h);
        stringBuffer.append("\r\nCreatedCommentID:");
        stringBuffer.append(this.f59138i);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f59139j);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f59140k);
        stringBuffer.append("\r\nQueryKey:");
        stringBuffer.append(this.f59141l);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f59142m);
        return stringBuffer.toString();
    }
}
