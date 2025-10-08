package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderEnterMentionListStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53862d;

    /* renamed from: e, reason: collision with root package name */
    public String f53863e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53864f = "";

    @Override // ql3.a
    public int g() {
        return 19760;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53862d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53863e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53864f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterTimeStampMs:");
        stringBuffer.append(this.f53862d);
        stringBuffer.append("\r\nFinerUsername:");
        stringBuffer.append(this.f53863e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53864f);
        return stringBuffer.toString();
    }
}
