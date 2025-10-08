package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderMultiTaskEnterStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54605d;

    /* renamed from: e, reason: collision with root package name */
    public String f54606e = "";

    @Override // ql3.a
    public int g() {
        return 23850;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54605d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54606e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("opType:");
        stringBuffer.append(this.f54605d);
        stringBuffer.append("\r\nopDesc:");
        stringBuffer.append(this.f54606e);
        return stringBuffer.toString();
    }
}
