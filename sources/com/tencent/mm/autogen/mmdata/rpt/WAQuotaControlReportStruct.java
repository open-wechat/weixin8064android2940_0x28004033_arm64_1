package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAQuotaControlReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f59125e;

    /* renamed from: f, reason: collision with root package name */
    public long f59126f;

    /* renamed from: g, reason: collision with root package name */
    public long f59127g;

    /* renamed from: j, reason: collision with root package name */
    public long f59130j;

    /* renamed from: d, reason: collision with root package name */
    public String f59124d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59128h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59129i = "";

    @Override // ql3.a
    public int g() {
        return 31577;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59124d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59125e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59126f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59127g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59128h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59129i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59130j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f59124d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f59125e);
        stringBuffer.append("\r\nsavedSpaceSize:");
        stringBuffer.append(this.f59126f);
        stringBuffer.append("\r\nrealSpaceSize:");
        stringBuffer.append(this.f59127g);
        stringBuffer.append("\r\nfilePath:");
        stringBuffer.append(this.f59128h);
        stringBuffer.append("\r\nfileOp:");
        stringBuffer.append(this.f59129i);
        stringBuffer.append("\r\nsizeDiff:");
        stringBuffer.append(this.f59130j);
        return stringBuffer.toString();
    }
}
