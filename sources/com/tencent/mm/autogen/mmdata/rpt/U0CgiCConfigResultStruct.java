package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class U0CgiCConfigResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58436d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f58437e = -1;

    @Override // ql3.a
    public int g() {
        return 20151;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58436d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58437e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("configId:");
        stringBuffer.append(this.f58436d);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f58437e);
        return stringBuffer.toString();
    }
}
