package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MaasTemplateResReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56148d;

    /* renamed from: e, reason: collision with root package name */
    public String f56149e = "";

    @Override // ql3.a
    public int g() {
        return 25161;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56148d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56149e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ResType:");
        stringBuffer.append(this.f56148d);
        stringBuffer.append("\r\nSubTypeList:");
        stringBuffer.append(this.f56149e);
        return stringBuffer.toString();
    }
}
