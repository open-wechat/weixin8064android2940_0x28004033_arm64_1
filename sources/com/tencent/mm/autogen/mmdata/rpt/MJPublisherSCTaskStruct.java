package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MJPublisherSCTaskStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f55903i;

    /* renamed from: j, reason: collision with root package name */
    public int f55904j;

    /* renamed from: m, reason: collision with root package name */
    public int f55907m;

    /* renamed from: q, reason: collision with root package name */
    public int f55911q;

    /* renamed from: d, reason: collision with root package name */
    public String f55898d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55899e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55900f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55901g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55902h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55905k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55906l = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55908n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f55909o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f55910p = "";

    /* renamed from: r, reason: collision with root package name */
    public String f55912r = "";

    @Override // ql3.a
    public int g() {
        return 29693;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55898d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55899e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55900f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55901g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55902h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55903i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55904j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55905k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55906l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55907m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55908n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55909o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55910p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55911q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55912r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublisherSessionID:");
        stringBuffer.append(this.f55898d);
        stringBuffer.append("\r\nEntryType:");
        stringBuffer.append(this.f55899e);
        stringBuffer.append("\r\nMaasSDKVersion:");
        stringBuffer.append(this.f55900f);
        stringBuffer.append("\r\nTaskID:");
        stringBuffer.append(this.f55901g);
        stringBuffer.append("\r\nTaskName:");
        stringBuffer.append(this.f55902h);
        stringBuffer.append("\r\nBeginTime:");
        stringBuffer.append(this.f55903i);
        stringBuffer.append("\r\nDurationMillis:");
        stringBuffer.append(this.f55904j);
        stringBuffer.append("\r\nEndReason:");
        stringBuffer.append(this.f55905k);
        stringBuffer.append("\r\nTemplateID:");
        stringBuffer.append(this.f55906l);
        stringBuffer.append("\r\nTemplateIndex:");
        stringBuffer.append(this.f55907m);
        stringBuffer.append("\r\nTemplateSelectionReason:");
        stringBuffer.append(this.f55908n);
        stringBuffer.append("\r\nCameraInUse:");
        stringBuffer.append(this.f55909o);
        stringBuffer.append("\r\nDetails:");
        stringBuffer.append(this.f55910p);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f55911q);
        stringBuffer.append("\r\nPostId:");
        stringBuffer.append(this.f55912r);
        return stringBuffer.toString();
    }
}
