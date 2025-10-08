package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class ContactTagManagementReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53018d;

    /* renamed from: e, reason: collision with root package name */
    public long f53019e;

    /* renamed from: f, reason: collision with root package name */
    public long f53020f;

    /* renamed from: g, reason: collision with root package name */
    public long f53021g;

    /* renamed from: h, reason: collision with root package name */
    public long f53022h;

    @Override // ql3.a
    public int g() {
        return 24176;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53018d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53019e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53020f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53021g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53022h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("source:");
        stringBuffer.append(this.f53018d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53019e);
        stringBuffer.append("\r\noperate_label_cnt:");
        stringBuffer.append(this.f53020f);
        stringBuffer.append("\r\nadd_member_cnt:");
        stringBuffer.append(this.f53021g);
        stringBuffer.append("\r\nremove_member_cnt:");
        stringBuffer.append(this.f53022h);
        return stringBuffer.toString();
    }
}
