package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MagicBrushCardPerformanceReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56168f;

    /* renamed from: g, reason: collision with root package name */
    public long f56169g;

    /* renamed from: d, reason: collision with root package name */
    public String f56166d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56167e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56170h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56171i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56172j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56173k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56174l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56175m = "";

    /* renamed from: n, reason: collision with root package name */
    public final String f56176n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56177o = "";

    @Override // ql3.a
    public int g() {
        return 27297;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56166d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56167e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56168f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56169g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56170h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56171i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56172j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56173k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56174l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56175m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56176n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56177o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f56166d);
        stringBuffer.append("\r\nCardName:");
        stringBuffer.append(this.f56167e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56168f);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f56169g);
        stringBuffer.append("\r\nExtra0:");
        stringBuffer.append(this.f56170h);
        stringBuffer.append("\r\nExtra1:");
        stringBuffer.append(this.f56171i);
        stringBuffer.append("\r\nExtra2:");
        stringBuffer.append(this.f56172j);
        stringBuffer.append("\r\nExtra3:");
        stringBuffer.append(this.f56173k);
        stringBuffer.append("\r\nExtra4:");
        stringBuffer.append(this.f56174l);
        stringBuffer.append("\r\nExtra5:");
        stringBuffer.append(this.f56175m);
        stringBuffer.append("\r\nExtra6:");
        stringBuffer.append(this.f56176n);
        stringBuffer.append("\r\nBizName:");
        stringBuffer.append(this.f56177o);
        return stringBuffer.toString();
    }
}
