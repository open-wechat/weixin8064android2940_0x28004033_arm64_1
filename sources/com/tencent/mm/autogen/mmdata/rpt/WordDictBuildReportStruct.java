package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WordDictBuildReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60081d;

    /* renamed from: e, reason: collision with root package name */
    public long f60082e;

    /* renamed from: f, reason: collision with root package name */
    public long f60083f;

    @Override // ql3.a
    public int g() {
        return 20734;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60081d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60082e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60083f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("WordCount:");
        stringBuffer.append(this.f60081d);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f60082e);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f60083f);
        return stringBuffer.toString();
    }
}
