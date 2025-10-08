package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MagicAdReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56154f;

    /* renamed from: g, reason: collision with root package name */
    public int f56155g;

    /* renamed from: d, reason: collision with root package name */
    public String f56152d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56153e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56156h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56157i = "";

    @Override // ql3.a
    public int g() {
        return 35978;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56152d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56153e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56154f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56155g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56156h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56157i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PosId:");
        stringBuffer.append(this.f56152d);
        stringBuffer.append("\r\nAid:");
        stringBuffer.append(this.f56153e);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56154f);
        stringBuffer.append("\r\nValue:");
        stringBuffer.append(this.f56155g);
        stringBuffer.append("\r\nExtra:");
        stringBuffer.append(this.f56156h);
        stringBuffer.append("\r\nExtra2:");
        stringBuffer.append(this.f56157i);
        return stringBuffer.toString();
    }
}
