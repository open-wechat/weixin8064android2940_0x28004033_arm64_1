package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class VideoSendReporterStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58696e;

    /* renamed from: f, reason: collision with root package name */
    public long f58697f;

    /* renamed from: h, reason: collision with root package name */
    public long f58699h;

    /* renamed from: i, reason: collision with root package name */
    public long f58700i;

    /* renamed from: j, reason: collision with root package name */
    public long f58701j;

    /* renamed from: k, reason: collision with root package name */
    public long f58702k;

    /* renamed from: l, reason: collision with root package name */
    public int f58703l;

    /* renamed from: d, reason: collision with root package name */
    public String f58695d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58698g = "";

    /* renamed from: m, reason: collision with root package name */
    public String f58704m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f58705n = "";

    @Override // ql3.a
    public int g() {
        return 24975;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58695d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58696e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58697f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58698g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58699h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58700i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58701j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58702k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58703l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58704m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58705n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f58695d);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f58696e);
        stringBuffer.append("\r\nVideoSource:");
        stringBuffer.append(this.f58697f);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f58698g);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f58699h);
        stringBuffer.append("\r\nOriginSize:");
        stringBuffer.append(this.f58700i);
        stringBuffer.append("\r\nCompressSize:");
        stringBuffer.append(this.f58701j);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58702k);
        stringBuffer.append("\r\nFailReason:");
        stringBuffer.append(this.f58703l);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f58704m);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f58705n);
        return stringBuffer.toString();
    }
}
