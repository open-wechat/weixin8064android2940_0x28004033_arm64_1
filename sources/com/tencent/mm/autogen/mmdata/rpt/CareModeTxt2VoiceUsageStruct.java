package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class CareModeTxt2VoiceUsageStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52862d;

    /* renamed from: e, reason: collision with root package name */
    public long f52863e;

    /* renamed from: f, reason: collision with root package name */
    public final String f52864f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f52865g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f52866h;

    /* renamed from: i, reason: collision with root package name */
    public long f52867i;

    /* renamed from: j, reason: collision with root package name */
    public long f52868j;

    @Override // ql3.a
    public int g() {
        return 25904;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52862d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52863e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52864f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52865g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52866h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52867i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52868j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sentenceCount:");
        stringBuffer.append(this.f52862d);
        stringBuffer.append("\r\nidentifyCount:");
        stringBuffer.append(this.f52863e);
        stringBuffer.append("\r\nidentifyLangArray:");
        stringBuffer.append(this.f52864f);
        stringBuffer.append("\r\nunidentifyLangArray:");
        stringBuffer.append(this.f52865g);
        stringBuffer.append("\r\nchatType:");
        stringBuffer.append(this.f52866h);
        stringBuffer.append("\r\nmsgid:");
        stringBuffer.append(this.f52867i);
        stringBuffer.append("\r\nreportSource:");
        stringBuffer.append(this.f52868j);
        return stringBuffer.toString();
    }
}
