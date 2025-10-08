package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderLiveNearbyActionLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54350d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54351e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f54352f = "";

    @Override // ql3.a
    public int g() {
        return 21674;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f54350d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54351e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54352f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionTS:0\r\nAction:0\r\nSessionId:");
        stringBuffer.append(this.f54350d);
        stringBuffer.append("\r\nClickid:0\r\nContextId:");
        stringBuffer.append(this.f54351e);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54352f);
        return stringBuffer.toString();
    }
}
