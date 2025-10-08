package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MvVideoPlayReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56701d;

    /* renamed from: h, reason: collision with root package name */
    public long f56705h;

    /* renamed from: i, reason: collision with root package name */
    public long f56706i;

    /* renamed from: j, reason: collision with root package name */
    public long f56707j;

    /* renamed from: l, reason: collision with root package name */
    public long f56709l;

    /* renamed from: e, reason: collision with root package name */
    public String f56702e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56703f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56704g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56708k = "";

    @Override // ql3.a
    public int g() {
        return 22222;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56701d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56702e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56703f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56704g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56705h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56706i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56707j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56708k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56709l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f56701d);
        stringBuffer.append("\r\ncontextId:");
        stringBuffer.append(this.f56702e);
        stringBuffer.append("\r\nmvObjectId:");
        stringBuffer.append(this.f56703f);
        stringBuffer.append("\r\nmvNonceId:");
        stringBuffer.append(this.f56704g);
        stringBuffer.append("\r\nFirstFrameTime:");
        stringBuffer.append(this.f56705h);
        stringBuffer.append("\r\nWaittingCount:");
        stringBuffer.append(this.f56706i);
        stringBuffer.append("\r\nPlayTime:");
        stringBuffer.append(this.f56707j);
        stringBuffer.append("\r\nVideoPlayInfo:");
        stringBuffer.append(this.f56708k);
        stringBuffer.append("\r\nVideoErrCount:");
        stringBuffer.append(this.f56709l);
        return stringBuffer.toString();
    }
}
