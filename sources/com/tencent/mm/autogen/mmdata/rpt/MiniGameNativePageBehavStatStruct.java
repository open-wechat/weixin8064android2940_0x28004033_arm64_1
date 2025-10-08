package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class MiniGameNativePageBehavStatStruct extends a {

    /* renamed from: d */
    public String f56314d = "";

    /* renamed from: e */
    public long f56315e = 0;

    /* renamed from: f */
    public long f56316f = 0;

    /* renamed from: g */
    public long f56317g = 0;

    /* renamed from: h */
    public long f56318h = 0;

    /* renamed from: i */
    public long f56319i = 0;

    /* renamed from: j */
    public long f56320j = 0;

    /* renamed from: k */
    public long f56321k = 0;

    /* renamed from: l */
    public final String f56322l = "";

    /* renamed from: m */
    public String f56323m = "";

    @Override // ql3.a
    public int g() {
        return 31766;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56314d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56315e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56316f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56317g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56318h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56319i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56320j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56321k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56322l);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56323m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f56314d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f56315e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f56316f);
        stringBuffer.append("\r\nClassID:");
        stringBuffer.append(this.f56317g);
        stringBuffer.append("\r\nSceneID:");
        stringBuffer.append(this.f56318h);
        stringBuffer.append("\r\nUIArea:");
        stringBuffer.append(this.f56319i);
        stringBuffer.append("\r\nPositionID:");
        stringBuffer.append(this.f56320j);
        stringBuffer.append("\r\nActionID:");
        stringBuffer.append(this.f56321k);
        stringBuffer.append("\r\nFuncType:0\r\nFuncID:");
        stringBuffer.append(this.f56322l);
        stringBuffer.append("\r\nSSID:0\r\nExternInfo:");
        stringBuffer.append(this.f56323m);
        return stringBuffer.toString();
    }
}
