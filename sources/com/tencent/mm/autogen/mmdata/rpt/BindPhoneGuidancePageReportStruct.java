package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class BindPhoneGuidancePageReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52688d;

    /* renamed from: e, reason: collision with root package name */
    public long f52689e;

    /* renamed from: f, reason: collision with root package name */
    public long f52690f;

    /* renamed from: g, reason: collision with root package name */
    public final String f52691g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52692h = "";

    @Override // ql3.a
    public int g() {
        return 23947;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52688d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52689e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52690f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52691g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52692h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f52688d);
        stringBuffer.append("\r\nPageID:");
        stringBuffer.append(this.f52689e);
        stringBuffer.append("\r\nModuleID:");
        stringBuffer.append(this.f52690f);
        stringBuffer.append("\r\nActionInfo:");
        stringBuffer.append(this.f52691g);
        stringBuffer.append("\r\nGuidanceScene:");
        stringBuffer.append(this.f52692h);
        return stringBuffer.toString();
    }
}
