package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class WevisionSwitchResStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f60077e;

    /* renamed from: f, reason: collision with root package name */
    public int f60078f;

    /* renamed from: d, reason: collision with root package name */
    public int f60076d = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f60079g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60080h = "";

    @Override // ql3.a
    public int g() {
        return 26428;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60076d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60077e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60078f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60079g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60080h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppSDKVersion:");
        stringBuffer.append(this.f60076d);
        stringBuffer.append("\r\nBusinessType:");
        stringBuffer.append(this.f60077e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f60078f);
        stringBuffer.append("\r\nCgiSwitchRes:");
        stringBuffer.append(this.f60079g);
        stringBuffer.append("\r\nSwitchRes:");
        stringBuffer.append(this.f60080h);
        return stringBuffer.toString();
    }
}
