package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderJointBusinessWithContextIDStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54162d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54163e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54164f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54165g = "";

    @Override // ql3.a
    public int g() {
        return 21140;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54162d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54163e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54164f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54165g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("contextid:");
        stringBuffer.append(this.f54162d);
        stringBuffer.append("\r\nReportExtraInfo:");
        stringBuffer.append(this.f54163e);
        stringBuffer.append("\r\nEnterSourceFeedid:");
        stringBuffer.append(this.f54164f);
        stringBuffer.append("\r\nEnterSourceUsername:");
        stringBuffer.append(this.f54165g);
        return stringBuffer.toString();
    }
}
