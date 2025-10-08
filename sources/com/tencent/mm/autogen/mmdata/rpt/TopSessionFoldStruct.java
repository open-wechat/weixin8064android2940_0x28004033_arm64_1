package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class TopSessionFoldStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58392d;

    /* renamed from: e, reason: collision with root package name */
    public long f58393e;

    @Override // ql3.a
    public int g() {
        return 23511;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58392d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58393e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TopCount:");
        stringBuffer.append(this.f58392d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58393e);
        return stringBuffer.toString();
    }
}
