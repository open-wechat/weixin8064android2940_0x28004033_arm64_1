package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class ring_author_clickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60238d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f60239e;

    @Override // ql3.a
    public int g() {
        return 25447;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60238d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60239e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feedid:");
        stringBuffer.append(this.f60238d);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f60239e);
        return stringBuffer.toString();
    }
}
