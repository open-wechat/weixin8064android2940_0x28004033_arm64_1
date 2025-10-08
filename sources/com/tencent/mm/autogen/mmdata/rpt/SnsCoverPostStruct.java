package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCoverPostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57595d;

    /* renamed from: e, reason: collision with root package name */
    public int f57596e;

    /* renamed from: f, reason: collision with root package name */
    public String f57597f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57598g = "";

    @Override // ql3.a
    public int g() {
        return 23664;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57595d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57596e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57597f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57598g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContentSource:");
        stringBuffer.append(this.f57595d);
        stringBuffer.append("\r\nContentType:");
        stringBuffer.append(this.f57596e);
        stringBuffer.append("\r\nPublishID:");
        stringBuffer.append(this.f57597f);
        stringBuffer.append("\r\nFinderFeedID:");
        stringBuffer.append(this.f57598g);
        return stringBuffer.toString();
    }

    public SnsCoverPostStruct p(String str) {
        this.f57597f = b("PublishID", str, true);
        return this;
    }
}
