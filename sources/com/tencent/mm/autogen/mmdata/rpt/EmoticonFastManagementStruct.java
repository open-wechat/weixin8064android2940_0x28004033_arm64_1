package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonFastManagementStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53286d;

    /* renamed from: e, reason: collision with root package name */
    public int f53287e;

    /* renamed from: f, reason: collision with root package name */
    public String f53288f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53289g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f53290h;

    @Override // ql3.a
    public int g() {
        return 19434;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53286d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53287e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53288f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53289g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53290h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f53286d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53287e);
        stringBuffer.append("\r\nPid:");
        stringBuffer.append(this.f53288f);
        stringBuffer.append("\r\nMd5:");
        stringBuffer.append(this.f53289g);
        stringBuffer.append("\r\nIndex:");
        stringBuffer.append(this.f53290h);
        return stringBuffer.toString();
    }
}
