package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WeAppWidgetSwitchStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f59983d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f59984e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f59985f = "";

    @Override // ql3.a
    public int g() {
        return 14688;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f59983d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59984e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59985f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionType:0\r\nclientTimestamp:0\r\nappId:");
        stringBuffer.append(this.f59983d);
        stringBuffer.append("\r\nserviceType:0\r\nstatBuffer:");
        stringBuffer.append(this.f59984e);
        stringBuffer.append("\r\nswitchId:");
        stringBuffer.append(this.f59985f);
        return stringBuffer.toString();
    }
}
