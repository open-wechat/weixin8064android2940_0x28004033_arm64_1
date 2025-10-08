package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AndroidSensitiveApiCheckStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52422d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52423e = "";

    @Override // ql3.a
    public int g() {
        return 22948;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52422d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52423e);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ApiName:");
        stringBuffer.append(this.f52422d);
        stringBuffer.append("\r\nApiCaller:");
        stringBuffer.append(this.f52423e);
        stringBuffer.append("\r\nCallCount:0\r\nCacheCallCount:0\r\nRealCallCount:0\r\nDiffCallCount:0");
        return stringBuffer.toString();
    }
}
