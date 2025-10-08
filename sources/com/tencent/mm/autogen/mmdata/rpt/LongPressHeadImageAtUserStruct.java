package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class LongPressHeadImageAtUserStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55867d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55868e;

    /* renamed from: f, reason: collision with root package name */
    public long f55869f;

    @Override // ql3.a
    public int g() {
        return 22595;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55867d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55868e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55869f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f55867d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f55868e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f55869f);
        return stringBuffer.toString();
    }
}
