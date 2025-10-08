package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AppBrandWidgetReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52569d;

    /* renamed from: e, reason: collision with root package name */
    public int f52570e;

    /* renamed from: f, reason: collision with root package name */
    public int f52571f;

    @Override // ql3.a
    public int g() {
        return 26449;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52569d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52570e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52571f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("widget_id:");
        stringBuffer.append(this.f52569d);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f52570e);
        stringBuffer.append("\r\napp_num:");
        stringBuffer.append(this.f52571f);
        return stringBuffer.toString();
    }
}
