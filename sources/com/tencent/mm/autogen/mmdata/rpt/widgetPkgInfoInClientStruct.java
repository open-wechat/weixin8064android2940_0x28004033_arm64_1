package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class widgetPkgInfoInClientStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60311d = "";

    @Override // ql3.a
    public int g() {
        return 15779;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60311d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("canPreload:0\r\nexistPkgInfo:");
        stringBuffer.append(this.f60311d);
        return stringBuffer.toString();
    }
}
