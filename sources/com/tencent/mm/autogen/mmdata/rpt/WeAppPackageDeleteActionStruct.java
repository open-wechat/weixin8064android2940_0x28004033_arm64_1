package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WeAppPackageDeleteActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59423d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59424e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59425f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59426g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59427h = 0;

    /* renamed from: i, reason: collision with root package name */
    public final String f59428i = "";

    @Override // ql3.a
    public int g() {
        return 15402;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59423d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59424e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59425f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59426g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59427h);
        stringBuffer.append(",0,0,0,0,0,0,");
        stringBuffer.append(this.f59428i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("DeleteReason:");
        stringBuffer.append(this.f59423d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59424e);
        stringBuffer.append("\r\nDebugType:");
        stringBuffer.append(this.f59425f);
        stringBuffer.append("\r\nDeleteCount:");
        stringBuffer.append(this.f59426g);
        stringBuffer.append("\r\nAbtestStatus:");
        stringBuffer.append(this.f59427h);
        stringBuffer.append("\r\nLRUDeleteSize:0\r\nweappDirSizeBeforeLRUDelete:0\r\nweappDirSizePercentBeforeLRUDelete:0\r\nweappDirSizeAfterLRUDelete:0\r\nweappDirSizePercentAfterLRUDelete:0\r\nExpiredDeleteSize:0\r\nAppIdList:");
        stringBuffer.append(this.f59428i);
        return stringBuffer.toString();
    }
}
