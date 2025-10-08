package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class ThirdAppRegisterStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58311d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58312e = 0;

    @Override // ql3.a
    public int g() {
        return 16996;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58311d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58312e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ThirdAppType:");
        stringBuffer.append(this.f58311d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58312e);
        return stringBuffer.toString();
    }
}
