package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderUserFlowActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55126d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55127e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55128f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55129g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55130h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55131i = "";

    @Override // ql3.a
    public int g() {
        return 23462;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55126d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55127e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55128f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55129g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55130h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55131i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("biz_id:");
        stringBuffer.append(this.f55126d);
        stringBuffer.append("\r\nflow_id:");
        stringBuffer.append(this.f55127e);
        stringBuffer.append("\r\nevent_id:");
        stringBuffer.append(this.f55128f);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f55129g);
        stringBuffer.append("\r\nfinderuin:");
        stringBuffer.append(this.f55130h);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f55131i);
        return stringBuffer.toString();
    }
}
