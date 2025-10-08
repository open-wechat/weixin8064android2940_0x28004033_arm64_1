package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class finder_live_fluent_reportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f60195d;

    /* renamed from: e, reason: collision with root package name */
    public int f60196e;

    /* renamed from: f, reason: collision with root package name */
    public int f60197f;

    /* renamed from: g, reason: collision with root package name */
    public String f60198g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60199h = "";

    @Override // ql3.a
    public int g() {
        return 30147;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60195d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60196e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60197f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60198g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60199h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("type:");
        stringBuffer.append(this.f60195d);
        stringBuffer.append("\r\nversion:");
        stringBuffer.append(this.f60196e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f60197f);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f60198g);
        stringBuffer.append("\r\nextraJson:");
        stringBuffer.append(this.f60199h);
        return stringBuffer.toString();
    }
}
