package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class MagicBrushMonitorStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f56191e;

    /* renamed from: g, reason: collision with root package name */
    public long f56193g;

    /* renamed from: d, reason: collision with root package name */
    public String f56190d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56192f = "";

    @Override // ql3.a
    public int g() {
        return 26632;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56190d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56191e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56192f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56193g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("key:");
        stringBuffer.append(this.f56190d);
        stringBuffer.append("\r\nvalue:");
        stringBuffer.append(this.f56191e);
        stringBuffer.append("\r\nextra:");
        stringBuffer.append(this.f56192f);
        stringBuffer.append("\r\nreportTime:");
        stringBuffer.append(this.f56193g);
        return stringBuffer.toString();
    }
}
