package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class MJPublisherEventStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public int f55883i;

    /* renamed from: d, reason: collision with root package name */
    public String f55878d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55879e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55880f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55881g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55882h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55884j = "";

    @Override // ql3.a
    public int g() {
        return 29694;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55878d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55879e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55880f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55881g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55882h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55883i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55884j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublisherSessionID:");
        stringBuffer.append(this.f55878d);
        stringBuffer.append("\r\nEntryType:");
        stringBuffer.append(this.f55879e);
        stringBuffer.append("\r\nMaasSDKVersion:");
        stringBuffer.append(this.f55880f);
        stringBuffer.append("\r\nEventName:");
        stringBuffer.append(this.f55881g);
        stringBuffer.append("\r\nDetails:");
        stringBuffer.append(this.f55882h);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f55883i);
        stringBuffer.append("\r\nPostId:");
        stringBuffer.append(this.f55884j);
        return stringBuffer.toString();
    }
}
