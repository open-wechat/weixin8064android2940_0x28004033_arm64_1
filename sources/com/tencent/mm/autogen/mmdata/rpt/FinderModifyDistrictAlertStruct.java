package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderModifyDistrictAlertStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54579d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54580e = "";

    @Override // ql3.a
    public int g() {
        return 19431;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54579d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54580e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f54579d);
        stringBuffer.append("\r\nAction:0\r\nSessionId:");
        stringBuffer.append(this.f54580e);
        return stringBuffer.toString();
    }
}
