package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class RingToneHomePageActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57098d;

    /* renamed from: f, reason: collision with root package name */
    public long f57100f;

    /* renamed from: i, reason: collision with root package name */
    public long f57103i;

    /* renamed from: j, reason: collision with root package name */
    public long f57104j;

    /* renamed from: e, reason: collision with root package name */
    public String f57099e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57101g = "";

    /* renamed from: h, reason: collision with root package name */
    public final int f57102h = -1;

    @Override // ql3.a
    public int g() {
        return 23612;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57098d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57099e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57100f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57101g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57102h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57103i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57104j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f57098d);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f57099e);
        stringBuffer.append("\r\nfeedtype:");
        stringBuffer.append(this.f57100f);
        stringBuffer.append("\r\ntousername:");
        stringBuffer.append(this.f57101g);
        stringBuffer.append("\r\nis_individual:");
        stringBuffer.append(this.f57102h);
        stringBuffer.append("\r\nis_valid:");
        stringBuffer.append(this.f57103i);
        stringBuffer.append("\r\nis_vibrate:");
        stringBuffer.append(this.f57104j);
        return stringBuffer.toString();
    }
}
