package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class XFileOtherAppActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60169d;

    /* renamed from: e, reason: collision with root package name */
    public long f60170e;

    /* renamed from: f, reason: collision with root package name */
    public String f60171f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60172g = "";

    @Override // ql3.a
    public int g() {
        return 27653;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60169d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60170e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60171f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60172g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f60169d);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f60170e);
        stringBuffer.append("\r\nOtherInfo:");
        stringBuffer.append(this.f60171f);
        stringBuffer.append("\r\nFileFormat:");
        stringBuffer.append(this.f60172g);
        return stringBuffer.toString();
    }
}
