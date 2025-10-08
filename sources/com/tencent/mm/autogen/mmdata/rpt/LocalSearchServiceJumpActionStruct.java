package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LocalSearchServiceJumpActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55862d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55863e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55864f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f55865g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f55866h = "";

    @Override // ql3.a
    public int g() {
        return 16019;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55862d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55863e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55864f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55865g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55866h);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:0\r\nSearchId:");
        stringBuffer.append(this.f55862d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f55863e);
        stringBuffer.append("\r\nQuery:");
        stringBuffer.append(this.f55864f);
        stringBuffer.append("\r\nJumpType:0\r\nPath:");
        stringBuffer.append(this.f55865g);
        stringBuffer.append("\r\nWeappUsrname:");
        stringBuffer.append(this.f55866h);
        stringBuffer.append("\r\nServiceType:0");
        return stringBuffer.toString();
    }
}
