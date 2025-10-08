package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsSQLExecuteReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57793d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f57794e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57795f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f57796g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57797h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f57798i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f57799j = -1;

    @Override // ql3.a
    public int g() {
        return 26209;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57793d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57794e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57795f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57796g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57797h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57798i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57799j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OriginDbCount:");
        stringBuffer.append(this.f57793d);
        stringBuffer.append("\r\nSqlType:");
        stringBuffer.append(this.f57794e);
        stringBuffer.append("\r\nExecuteTime:");
        stringBuffer.append(this.f57795f);
        stringBuffer.append("\r\nSql:");
        stringBuffer.append(this.f57796g);
        stringBuffer.append("\r\nStack:");
        stringBuffer.append(this.f57797h);
        stringBuffer.append("\r\nIsBeforeFirstTimeClean:");
        stringBuffer.append(this.f57798i);
        stringBuffer.append("\r\nIsMainThread:");
        stringBuffer.append(this.f57799j);
        return stringBuffer.toString();
    }
}
