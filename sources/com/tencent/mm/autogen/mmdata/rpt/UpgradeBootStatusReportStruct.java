package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class UpgradeBootStatusReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58571d;

    /* renamed from: e, reason: collision with root package name */
    public long f58572e;

    /* renamed from: f, reason: collision with root package name */
    public long f58573f;

    /* renamed from: g, reason: collision with root package name */
    public long f58574g;

    /* renamed from: h, reason: collision with root package name */
    public long f58575h;

    /* renamed from: i, reason: collision with root package name */
    public long f58576i;

    /* renamed from: j, reason: collision with root package name */
    public long f58577j;

    /* renamed from: k, reason: collision with root package name */
    public long f58578k;

    @Override // ql3.a
    public int g() {
        return 23550;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58571d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58572e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58573f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58574g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58575h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58576i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58577j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58578k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BootType:");
        stringBuffer.append(this.f58571d);
        stringBuffer.append("\r\nBootScene:");
        stringBuffer.append(this.f58572e);
        stringBuffer.append("\r\nMergeCode:");
        stringBuffer.append(this.f58573f);
        stringBuffer.append("\r\nMergeStayTime:");
        stringBuffer.append(this.f58574g);
        stringBuffer.append("\r\nUpdateWay:");
        stringBuffer.append(this.f58575h);
        stringBuffer.append("\r\nDownloadTime:");
        stringBuffer.append(this.f58576i);
        stringBuffer.append("\r\nPatchTotalTime:");
        stringBuffer.append(this.f58577j);
        stringBuffer.append("\r\nUseTotalTime:");
        stringBuffer.append(this.f58578k);
        return stringBuffer.toString();
    }
}
