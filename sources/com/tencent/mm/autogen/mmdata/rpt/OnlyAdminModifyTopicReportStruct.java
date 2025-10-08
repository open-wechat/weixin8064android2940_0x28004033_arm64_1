package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class OnlyAdminModifyTopicReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56862d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56863e;

    /* renamed from: f, reason: collision with root package name */
    public long f56864f;

    /* renamed from: g, reason: collision with root package name */
    public long f56865g;

    @Override // ql3.a
    public int g() {
        return 24874;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56862d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56863e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56864f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56865g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f56862d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f56863e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f56864f);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f56865g);
        return stringBuffer.toString();
    }
}
