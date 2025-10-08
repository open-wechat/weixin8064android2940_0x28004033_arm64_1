package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class UpgradeBootStageDetailReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58562d;

    /* renamed from: e, reason: collision with root package name */
    public long f58563e;

    /* renamed from: f, reason: collision with root package name */
    public long f58564f;

    /* renamed from: g, reason: collision with root package name */
    public long f58565g;

    /* renamed from: h, reason: collision with root package name */
    public long f58566h;

    /* renamed from: i, reason: collision with root package name */
    public long f58567i;

    /* renamed from: j, reason: collision with root package name */
    public long f58568j;

    /* renamed from: k, reason: collision with root package name */
    public long f58569k;

    /* renamed from: l, reason: collision with root package name */
    public long f58570l;

    @Override // ql3.a
    public int g() {
        return 25395;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58562d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58563e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58564f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58565g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58566h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58567i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58568j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58569k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58570l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BootStageType:");
        stringBuffer.append(this.f58562d);
        stringBuffer.append("\r\npatchWay:");
        stringBuffer.append(this.f58563e);
        stringBuffer.append("\r\nUpdateWay:");
        stringBuffer.append(this.f58564f);
        stringBuffer.append("\r\nMergeStayTime:");
        stringBuffer.append(this.f58565g);
        stringBuffer.append("\r\nDownloadTime:");
        stringBuffer.append(this.f58566h);
        stringBuffer.append("\r\nPatchTotalTime:");
        stringBuffer.append(this.f58567i);
        stringBuffer.append("\r\nUseTotalTime:");
        stringBuffer.append(this.f58568j);
        stringBuffer.append("\r\nerroCode:");
        stringBuffer.append(this.f58569k);
        stringBuffer.append("\r\ndownloadPatchSize:");
        stringBuffer.append(this.f58570l);
        return stringBuffer.toString();
    }
}
