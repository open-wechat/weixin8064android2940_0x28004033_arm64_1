package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class CircleSearchKvReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f52952e;

    /* renamed from: f, reason: collision with root package name */
    public int f52953f;

    /* renamed from: g, reason: collision with root package name */
    public long f52954g;

    /* renamed from: h, reason: collision with root package name */
    public int f52955h;

    /* renamed from: d, reason: collision with root package name */
    public String f52951d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52956i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f52957j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f52958k = "";

    @Override // ql3.a
    public int g() {
        return 33399;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52951d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52952e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52953f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52954g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52955h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52956i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52957j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52958k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f52951d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f52952e);
        stringBuffer.append("\r\nentrances:");
        stringBuffer.append(this.f52953f);
        stringBuffer.append("\r\naction_timestampms:");
        stringBuffer.append(this.f52954g);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f52955h);
        stringBuffer.append("\r\naction_value:");
        stringBuffer.append(this.f52956i);
        stringBuffer.append("\r\nsearchid:");
        stringBuffer.append(this.f52957j);
        stringBuffer.append("\r\nrequestid:");
        stringBuffer.append(this.f52958k);
        return stringBuffer.toString();
    }
}
