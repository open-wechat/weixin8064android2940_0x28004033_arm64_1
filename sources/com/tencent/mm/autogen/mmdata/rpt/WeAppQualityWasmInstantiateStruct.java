package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WeAppQualityWasmInstantiateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f59919d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f59920e = "";

    @Override // ql3.a
    public int g() {
        return 27227;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59919d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59920e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59919d);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59920e);
        stringBuffer.append("\r\nWasmCacheType:0");
        return stringBuffer.toString();
    }
}
