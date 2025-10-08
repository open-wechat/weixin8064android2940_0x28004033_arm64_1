package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppPackageCheckActionStruct extends a {

    /* renamed from: l, reason: collision with root package name */
    public long f59421l;

    /* renamed from: d, reason: collision with root package name */
    public long f59413d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59414e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59415f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59416g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59417h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59418i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59419j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59420k = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59422m = 0;

    @Override // ql3.a
    public int g() {
        return 15401;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59413d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59414e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59415f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59416g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59417h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59418i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59419j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59420k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59421l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59422m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AllPackageSize:");
        stringBuffer.append(this.f59413d);
        stringBuffer.append("\r\nAllPackageClientStoragePercent:");
        stringBuffer.append(this.f59414e);
        stringBuffer.append("\r\nClientStorageFreePercent:");
        stringBuffer.append(this.f59415f);
        stringBuffer.append("\r\nAbtestStatus:");
        stringBuffer.append(this.f59416g);
        stringBuffer.append("\r\nWeappCountThatHasPackage:");
        stringBuffer.append(this.f59417h);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f59418i);
        stringBuffer.append("\r\nStopByEnterForeground:");
        stringBuffer.append(this.f59419j);
        stringBuffer.append("\r\nPublibCount:");
        stringBuffer.append(this.f59420k);
        stringBuffer.append("\r\nJSCodeCacheSize:");
        stringBuffer.append(this.f59421l);
        stringBuffer.append("\r\nCostTimeInMs:");
        stringBuffer.append(this.f59422m);
        return stringBuffer.toString();
    }
}
