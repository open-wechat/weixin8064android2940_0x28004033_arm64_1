package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupUpgradeGuideHandleStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55564d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55565e;

    @Override // ql3.a
    public int g() {
        return 19352;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55564d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55565e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Roomid:");
        stringBuffer.append(this.f55564d);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f55565e);
        return stringBuffer.toString();
    }
}
