package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppFloatingVideoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59367d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59368e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59369f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59370g;

    /* renamed from: h, reason: collision with root package name */
    public long f59371h;

    @Override // ql3.a
    public int g() {
        return 18837;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59367d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59368e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59369f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59370g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59371h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59367d);
        stringBuffer.append("\r\nPagePath:");
        stringBuffer.append(this.f59368e);
        stringBuffer.append("\r\nVideoUrl:");
        stringBuffer.append(this.f59369f);
        stringBuffer.append("\r\nEventId:");
        stringBuffer.append(this.f59370g);
        stringBuffer.append("\r\nEventNote:");
        stringBuffer.append(this.f59371h);
        return stringBuffer.toString();
    }
}
