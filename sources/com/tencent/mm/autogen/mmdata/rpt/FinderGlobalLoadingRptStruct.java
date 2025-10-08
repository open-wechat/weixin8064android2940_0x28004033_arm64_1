package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderGlobalLoadingRptStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54097d;

    /* renamed from: e, reason: collision with root package name */
    public long f54098e;

    /* renamed from: f, reason: collision with root package name */
    public String f54099f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54100g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54101h = "";

    @Override // ql3.a
    public int g() {
        return 21680;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54097d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54098e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54099f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54100g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54101h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InnerVersion:");
        stringBuffer.append(this.f54097d);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f54098e);
        stringBuffer.append("\r\ndata:");
        stringBuffer.append(this.f54099f);
        stringBuffer.append("\r\ntag:");
        stringBuffer.append(this.f54100g);
        stringBuffer.append("\r\nmajorData:");
        stringBuffer.append(this.f54101h);
        return stringBuffer.toString();
    }
}
