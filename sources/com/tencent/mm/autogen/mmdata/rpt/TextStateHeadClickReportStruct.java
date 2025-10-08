package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class TextStateHeadClickReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58212e;

    /* renamed from: f, reason: collision with root package name */
    public long f58213f;

    /* renamed from: g, reason: collision with root package name */
    public long f58214g;

    /* renamed from: h, reason: collision with root package name */
    public long f58215h;

    /* renamed from: d, reason: collision with root package name */
    public String f58211d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58216i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58217j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f58218k = "";

    @Override // ql3.a
    public int g() {
        return 22210;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58211d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58212e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58213f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58214g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58215h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58216i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58217j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58218k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToUsername:");
        stringBuffer.append(this.f58211d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f58212e);
        stringBuffer.append("\r\nHasTextStatusIcon:");
        stringBuffer.append(this.f58213f);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f58214g);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f58215h);
        stringBuffer.append("\r\nSceneExtInfo:");
        stringBuffer.append(this.f58216i);
        stringBuffer.append("\r\nToStatusID:");
        stringBuffer.append(this.f58217j);
        stringBuffer.append("\r\nToStatusIconID:");
        stringBuffer.append(this.f58218k);
        return stringBuffer.toString();
    }
}
