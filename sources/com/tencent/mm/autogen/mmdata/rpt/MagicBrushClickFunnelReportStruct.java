package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MagicBrushClickFunnelReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56180f;

    /* renamed from: h, reason: collision with root package name */
    public long f56182h;

    /* renamed from: i, reason: collision with root package name */
    public long f56183i;

    /* renamed from: j, reason: collision with root package name */
    public long f56184j;

    /* renamed from: k, reason: collision with root package name */
    public long f56185k;

    /* renamed from: l, reason: collision with root package name */
    public int f56186l;

    /* renamed from: n, reason: collision with root package name */
    public long f56188n;

    /* renamed from: d, reason: collision with root package name */
    public String f56178d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56179e = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f56181g = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56187m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56189o = "";

    @Override // ql3.a
    public int g() {
        return 31860;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56178d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56179e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56180f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56181g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56182h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56183i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56184j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56185k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56186l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56187m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56188n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56189o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizName:");
        stringBuffer.append(this.f56178d);
        stringBuffer.append("\r\nSubScene:");
        stringBuffer.append(this.f56179e);
        stringBuffer.append("\r\nReportTime:");
        stringBuffer.append(this.f56180f);
        stringBuffer.append("\r\nClickId:");
        stringBuffer.append(this.f56181g);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f56182h);
        stringBuffer.append("\r\nEventType:");
        stringBuffer.append(this.f56183i);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56184j);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f56185k);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f56186l);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f56187m);
        stringBuffer.append("\r\nNewReportTime:");
        stringBuffer.append(this.f56188n);
        stringBuffer.append("\r\nCardName:");
        stringBuffer.append(this.f56189o);
        return stringBuffer.toString();
    }
}
