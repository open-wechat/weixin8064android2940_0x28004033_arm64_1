package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class StatusAffDBTecLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57936d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f57937e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57938f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f57939g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f57940h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57941i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57942j = 0;

    @Override // ql3.a
    public int g() {
        return 31845;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57936d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57937e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57938f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57939g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57940h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57941i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57942j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f57936d);
        stringBuffer.append("\r\nTaskType:");
        stringBuffer.append(this.f57937e);
        stringBuffer.append("\r\nTaskRetryNum:");
        stringBuffer.append(this.f57938f);
        stringBuffer.append("\r\nTaskId:");
        stringBuffer.append(this.f57939g);
        stringBuffer.append("\r\nTaskUseTimeMs:");
        stringBuffer.append(this.f57940h);
        stringBuffer.append("\r\nOldDBNum:");
        stringBuffer.append(this.f57941i);
        stringBuffer.append("\r\nTransferDBNum:");
        stringBuffer.append(this.f57942j);
        return stringBuffer.toString();
    }
}
