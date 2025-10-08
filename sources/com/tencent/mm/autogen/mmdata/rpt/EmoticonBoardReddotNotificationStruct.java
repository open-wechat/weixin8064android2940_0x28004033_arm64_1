package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonBoardReddotNotificationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53263d;

    /* renamed from: e, reason: collision with root package name */
    public int f53264e;

    /* renamed from: g, reason: collision with root package name */
    public int f53266g;

    /* renamed from: i, reason: collision with root package name */
    public int f53268i;

    /* renamed from: f, reason: collision with root package name */
    public String f53265f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53267h = "";

    @Override // ql3.a
    public int g() {
        return 19435;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53263d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53264e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53265f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53266g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53267h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53268i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f53263d);
        stringBuffer.append("\r\nIsRed:");
        stringBuffer.append(this.f53264e);
        stringBuffer.append("\r\nEnterPid:");
        stringBuffer.append(this.f53265f);
        stringBuffer.append("\r\nIndex:");
        stringBuffer.append(this.f53266g);
        stringBuffer.append("\r\nPid:");
        stringBuffer.append(this.f53267h);
        stringBuffer.append("\r\nNewPage:");
        stringBuffer.append(this.f53268i);
        return stringBuffer.toString();
    }

    public EmoticonBoardReddotNotificationStruct p(String str) {
        this.f53267h = b("Pid", str, true);
        return this;
    }
}
