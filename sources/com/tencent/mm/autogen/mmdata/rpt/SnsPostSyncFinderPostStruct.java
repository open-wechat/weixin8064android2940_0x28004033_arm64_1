package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class SnsPostSyncFinderPostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57771d;

    /* renamed from: e, reason: collision with root package name */
    public String f57772e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57773f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f57774g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f57775h;

    /* renamed from: i, reason: collision with root package name */
    public long f57776i;

    @Override // ql3.a
    public int g() {
        return 26531;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57771d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57772e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57773f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57774g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57775h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57776i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f57771d);
        stringBuffer.append("\r\nsnsfeedid:");
        stringBuffer.append(this.f57772e);
        stringBuffer.append("\r\nFinderPublishSessionId:");
        stringBuffer.append(this.f57773f);
        stringBuffer.append("\r\nMomentsPostSessionId:");
        stringBuffer.append(this.f57774g);
        stringBuffer.append("\r\nSendType:");
        stringBuffer.append(this.f57775h);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57776i);
        return stringBuffer.toString();
    }
}
