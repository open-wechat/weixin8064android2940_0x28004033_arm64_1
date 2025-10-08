package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class ResouceDownloadIdKeyReportSyncStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57081d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f57082e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57083f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f57084g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f57085h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57086i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57087j = 0;

    @Override // ql3.a
    public int g() {
        return 15166;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57081d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57082e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57083f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57084g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57085h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57086i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57087j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ResType:");
        stringBuffer.append(this.f57081d);
        stringBuffer.append("\r\nResSubType:");
        stringBuffer.append(this.f57082e);
        stringBuffer.append("\r\nResVersion:");
        stringBuffer.append(this.f57083f);
        stringBuffer.append("\r\nNetwork:");
        stringBuffer.append(this.f57084g);
        stringBuffer.append("\r\nReportId:");
        stringBuffer.append(this.f57085h);
        stringBuffer.append("\r\nReportKey:");
        stringBuffer.append(this.f57086i);
        stringBuffer.append("\r\nAndroidPathMigrate:");
        stringBuffer.append(this.f57087j);
        return stringBuffer.toString();
    }
}
