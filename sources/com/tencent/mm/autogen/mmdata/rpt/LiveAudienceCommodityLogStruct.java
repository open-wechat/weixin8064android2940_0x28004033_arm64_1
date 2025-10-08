package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class LiveAudienceCommodityLogStruct extends a {

    /* renamed from: k, reason: collision with root package name */
    public int f55740k;

    /* renamed from: d, reason: collision with root package name */
    public String f55733d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55734e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55735f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55736g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55737h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55738i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55739j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55741l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55742m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55743n = "";

    @Override // ql3.a
    public int g() {
        return 23782;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55733d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55734e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55735f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55736g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55737h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55738i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55739j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55740k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55741l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55742m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55743n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("LiveID:");
        stringBuffer.append(this.f55733d);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f55734e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f55735f);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f55736g);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f55737h);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f55738i);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f55739j);
        stringBuffer.append("\r\nEnterIconType:");
        stringBuffer.append(this.f55740k);
        stringBuffer.append("\r\nchnl_extra:");
        stringBuffer.append(this.f55741l);
        stringBuffer.append("\r\nEvent:");
        stringBuffer.append(this.f55742m);
        stringBuffer.append("\r\nParams:");
        stringBuffer.append(this.f55743n);
        return stringBuffer.toString();
    }

    public LiveAudienceCommodityLogStruct p(String str) {
        this.f55742m = b("Event", str, true);
        return this;
    }

    public LiveAudienceCommodityLogStruct q(String str) {
        this.f55743n = b("Params", str, true);
        return this;
    }
}
