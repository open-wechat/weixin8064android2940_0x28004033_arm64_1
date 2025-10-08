package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FinderSysMsgActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55054d;

    /* renamed from: e, reason: collision with root package name */
    public long f55055e;

    /* renamed from: f, reason: collision with root package name */
    public String f55056f = "";

    @Override // ql3.a
    public int g() {
        return 20849;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55054d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55055e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55056f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("msgType:");
        stringBuffer.append(this.f55054d);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f55055e);
        stringBuffer.append("\r\nmsgId:");
        stringBuffer.append(this.f55056f);
        return stringBuffer.toString();
    }
}
