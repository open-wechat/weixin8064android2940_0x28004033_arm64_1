package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class HellhoundSessionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55607d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55608e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55609f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f55610g = "";

    @Override // ql3.a
    public int g() {
        return 16121;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55607d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55608e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55609f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55610g);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PID:0\r\nPName:");
        stringBuffer.append(this.f55607d);
        stringBuffer.append("\r\nSession:");
        stringBuffer.append(this.f55608e);
        stringBuffer.append("\r\nquitSessionPage:");
        stringBuffer.append(this.f55609f);
        stringBuffer.append("\r\nPageFlow:");
        stringBuffer.append(this.f55610g);
        stringBuffer.append("\r\nPageFlowCount:0\r\nSeq:0\r\nSubSeq:0\r\nSubSeqSum:0");
        return stringBuffer.toString();
    }
}
