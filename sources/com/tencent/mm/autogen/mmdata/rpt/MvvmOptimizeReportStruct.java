package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MvvmOptimizeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56710d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56711e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56712f;

    /* renamed from: g, reason: collision with root package name */
    public long f56713g;

    @Override // ql3.a
    public int g() {
        return 23677;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56710d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56711e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56712f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56713g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f56710d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f56711e);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f56712f);
        stringBuffer.append("\r\nExptType:");
        stringBuffer.append(this.f56713g);
        return stringBuffer.toString();
    }
}
