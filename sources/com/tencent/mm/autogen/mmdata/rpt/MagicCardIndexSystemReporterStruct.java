package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class MagicCardIndexSystemReporterStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f56206f;

    /* renamed from: d, reason: collision with root package name */
    public String f56204d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56205e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56207g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56208h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56209i = "";

    @Override // ql3.a
    public int g() {
        return 31501;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56204d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56205e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56206f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56207g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56208h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56209i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizScene:");
        stringBuffer.append(this.f56204d);
        stringBuffer.append("\r\nBizSubScene:");
        stringBuffer.append(this.f56205e);
        stringBuffer.append("\r\nImplType:");
        stringBuffer.append(this.f56206f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56207g);
        stringBuffer.append("\r\nExtraJson:");
        stringBuffer.append(this.f56208h);
        stringBuffer.append("\r\nTraceId:");
        stringBuffer.append(this.f56209i);
        return stringBuffer.toString();
    }
}
