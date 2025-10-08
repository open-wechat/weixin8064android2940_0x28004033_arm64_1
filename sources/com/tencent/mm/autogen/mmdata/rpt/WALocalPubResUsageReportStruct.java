package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WALocalPubResUsageReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f59041f;

    /* renamed from: g, reason: collision with root package name */
    public long f59042g;

    /* renamed from: i, reason: collision with root package name */
    public long f59044i;

    /* renamed from: j, reason: collision with root package name */
    public long f59045j;

    /* renamed from: k, reason: collision with root package name */
    public long f59046k;

    /* renamed from: d, reason: collision with root package name */
    public String f59039d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59040e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59043h = "";

    @Override // ql3.a
    public int g() {
        return 30301;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59039d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59040e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59041f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59042g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59043h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59044i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59045j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59046k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Appid:");
        stringBuffer.append(this.f59039d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59040e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59041f);
        stringBuffer.append("\r\nDebugMode:");
        stringBuffer.append(this.f59042g);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59043h);
        stringBuffer.append("\r\nPubLibType:");
        stringBuffer.append(this.f59044i);
        stringBuffer.append("\r\nPubLibVersion:");
        stringBuffer.append(this.f59045j);
        stringBuffer.append("\r\nExpt:");
        stringBuffer.append(this.f59046k);
        return stringBuffer.toString();
    }
}
