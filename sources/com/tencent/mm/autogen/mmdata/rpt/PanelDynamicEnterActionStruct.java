package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class PanelDynamicEnterActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56913d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f56914e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f56915f = "";

    @Override // ql3.a
    public int g() {
        return 19194;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56913d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56914e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56915f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56913d);
        stringBuffer.append("\r\nIsRedDot:");
        stringBuffer.append(this.f56914e);
        stringBuffer.append("\r\nAppList:");
        stringBuffer.append(this.f56915f);
        return stringBuffer.toString();
    }
}
