package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupLiveShareCardStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55543e;

    /* renamed from: f, reason: collision with root package name */
    public long f55544f;

    /* renamed from: g, reason: collision with root package name */
    public long f55545g;

    /* renamed from: d, reason: collision with root package name */
    public String f55542d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55546h = "";

    @Override // ql3.a
    public int g() {
        return 22469;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55542d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55543e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55544f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55545g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55546h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f55542d);
        stringBuffer.append("\r\nReddotType:");
        stringBuffer.append(this.f55543e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55544f);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f55545g);
        stringBuffer.append("\r\nLiveIDList:");
        stringBuffer.append(this.f55546h);
        return stringBuffer.toString();
    }
}
