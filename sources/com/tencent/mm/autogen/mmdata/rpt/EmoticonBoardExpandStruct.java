package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonBoardExpandStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53260d;

    /* renamed from: e, reason: collision with root package name */
    public long f53261e;

    /* renamed from: f, reason: collision with root package name */
    public long f53262f;

    @Override // ql3.a
    public int g() {
        return 27327;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53260d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53261e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53262f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionTS:");
        stringBuffer.append(this.f53260d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53261e);
        stringBuffer.append("\r\ntabindex:");
        stringBuffer.append(this.f53262f);
        return stringBuffer.toString();
    }
}
