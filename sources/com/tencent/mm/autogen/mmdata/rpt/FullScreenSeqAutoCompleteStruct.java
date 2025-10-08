package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FullScreenSeqAutoCompleteStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55431d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f55432e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f55433f = 0;

    @Override // ql3.a
    public int g() {
        return 27027;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55431d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55432e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55433f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55431d);
        stringBuffer.append("\r\nCompleteSeq:");
        stringBuffer.append(this.f55432e);
        stringBuffer.append("\r\nIsFirstComplete:");
        stringBuffer.append(this.f55433f);
        return stringBuffer.toString();
    }
}
