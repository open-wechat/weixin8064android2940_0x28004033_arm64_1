package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class PanelEnterActionStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f56919g;

    /* renamed from: d, reason: collision with root package name */
    public String f56916d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56917e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f56918f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56920h = "";

    @Override // ql3.a
    public int g() {
        return 19959;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56916d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56917e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56918f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56919g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56920h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RoomName:");
        stringBuffer.append(this.f56916d);
        stringBuffer.append("\r\nIsRedDot:");
        stringBuffer.append(this.f56917e);
        stringBuffer.append("\r\nAppList:");
        stringBuffer.append(this.f56918f);
        stringBuffer.append("\r\nPanelPage:");
        stringBuffer.append(this.f56919g);
        stringBuffer.append("\r\nHasReddotAppList:");
        stringBuffer.append(this.f56920h);
        return stringBuffer.toString();
    }
}
