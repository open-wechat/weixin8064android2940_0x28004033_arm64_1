package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityWasmCachePrecompileStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59912d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59913e;

    /* renamed from: f, reason: collision with root package name */
    public long f59914f;

    /* renamed from: g, reason: collision with root package name */
    public long f59915g;

    /* renamed from: h, reason: collision with root package name */
    public long f59916h;

    /* renamed from: i, reason: collision with root package name */
    public long f59917i;

    /* renamed from: j, reason: collision with root package name */
    public long f59918j;

    @Override // ql3.a
    public int g() {
        return 27225;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59912d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59913e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59914f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59915g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59916h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59917i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59918j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59912d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59913e);
        stringBuffer.append("\r\nWasmBytesSize:");
        stringBuffer.append(this.f59914f);
        stringBuffer.append("\r\nCacheBytesSize:");
        stringBuffer.append(this.f59915g);
        stringBuffer.append("\r\nWasmCompileCost:");
        stringBuffer.append(this.f59916h);
        stringBuffer.append("\r\nWasmCompileFuncListCount:");
        stringBuffer.append(this.f59917i);
        stringBuffer.append("\r\nWasmCompileResult:");
        stringBuffer.append(this.f59918j);
        return stringBuffer.toString();
    }
}
