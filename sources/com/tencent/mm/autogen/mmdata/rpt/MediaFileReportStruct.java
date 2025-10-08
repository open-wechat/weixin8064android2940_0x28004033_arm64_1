package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class MediaFileReportStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f56239g;

    /* renamed from: h, reason: collision with root package name */
    public long f56240h;

    /* renamed from: k, reason: collision with root package name */
    public long f56243k;

    /* renamed from: d, reason: collision with root package name */
    public String f56236d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56237e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56238f = "";

    /* renamed from: i, reason: collision with root package name */
    public int f56241i = -1;

    /* renamed from: j, reason: collision with root package name */
    public String f56242j = "";

    @Override // ql3.a
    public int g() {
        return 27643;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56236d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56237e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56238f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56239g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56240h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56241i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56242j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56243k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MediaDirPath:");
        stringBuffer.append(this.f56236d);
        stringBuffer.append("\r\nMediaFilePath:");
        stringBuffer.append(this.f56237e);
        stringBuffer.append("\r\nModifiedTimeStr:");
        stringBuffer.append(this.f56238f);
        stringBuffer.append("\r\nModifiedTimeMs:");
        stringBuffer.append(this.f56239g);
        stringBuffer.append("\r\nMediaFileSize:");
        stringBuffer.append(this.f56240h);
        stringBuffer.append("\r\nOptType:");
        stringBuffer.append(this.f56241i);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f56242j);
        stringBuffer.append("\r\nDeleteCostTime:");
        stringBuffer.append(this.f56243k);
        return stringBuffer.toString();
    }
}
