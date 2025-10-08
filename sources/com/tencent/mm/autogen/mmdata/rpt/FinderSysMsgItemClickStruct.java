package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FinderSysMsgItemClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55057d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55058e;

    /* renamed from: f, reason: collision with root package name */
    public long f55059f;

    @Override // ql3.a
    public int g() {
        return 19947;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55057d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55058e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55059f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f55057d);
        stringBuffer.append("\r\nRedDotCount:");
        stringBuffer.append(this.f55058e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55059f);
        return stringBuffer.toString();
    }
}
