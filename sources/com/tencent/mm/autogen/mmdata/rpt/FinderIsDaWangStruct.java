package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class FinderIsDaWangStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54136d;

    /* renamed from: e, reason: collision with root package name */
    public long f54137e;

    @Override // ql3.a
    public int g() {
        return 22554;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54136d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54137e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("isOnDawang:");
        stringBuffer.append(this.f54136d);
        stringBuffer.append("\r\nnetType:");
        stringBuffer.append(this.f54137e);
        return stringBuffer.toString();
    }
}
