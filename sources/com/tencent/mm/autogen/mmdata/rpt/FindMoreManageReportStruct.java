package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FindMoreManageReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53598e;

    /* renamed from: f, reason: collision with root package name */
    public long f53599f;

    /* renamed from: g, reason: collision with root package name */
    public long f53600g;

    /* renamed from: d, reason: collision with root package name */
    public String f53597d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53601h = "";

    @Override // ql3.a
    public int g() {
        return 24037;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53597d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53598e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53599f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53600g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53601h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f53597d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53598e);
        stringBuffer.append("\r\nitem:");
        stringBuffer.append(this.f53599f);
        stringBuffer.append("\r\nbutton:");
        stringBuffer.append(this.f53600g);
        stringBuffer.append("\r\nexpose_items:");
        stringBuffer.append(this.f53601h);
        return stringBuffer.toString();
    }
}
