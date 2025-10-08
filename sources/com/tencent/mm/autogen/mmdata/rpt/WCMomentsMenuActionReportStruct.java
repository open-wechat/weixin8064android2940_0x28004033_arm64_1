package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WCMomentsMenuActionReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f59145f;

    /* renamed from: d, reason: collision with root package name */
    public int f59143d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59144e = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f59146g = "";

    @Override // ql3.a
    public int g() {
        return 25260;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59143d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59144e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59145f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59146g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene_:");
        stringBuffer.append(this.f59143d);
        stringBuffer.append("\r\nsnsinfo_:");
        stringBuffer.append(this.f59144e);
        stringBuffer.append("\r\naction_:");
        stringBuffer.append(this.f59145f);
        stringBuffer.append("\r\nforwardInfo_:");
        stringBuffer.append(this.f59146g);
        return stringBuffer.toString();
    }
}
