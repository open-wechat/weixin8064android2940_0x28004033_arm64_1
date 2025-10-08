package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class view_id_identifyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60266d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60267e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60268f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f60269g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f60270h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f60271i = "";

    @Override // ql3.a
    public int g() {
        return 19316;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60266d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60267e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60268f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60269g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60270h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60271i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ViewId:");
        stringBuffer.append(this.f60266d);
        stringBuffer.append("\r\nPageId:");
        stringBuffer.append(this.f60267e);
        stringBuffer.append("\r\nLayoutId:");
        stringBuffer.append(this.f60268f);
        stringBuffer.append("\r\nOpEvent:");
        stringBuffer.append(this.f60269g);
        stringBuffer.append("\r\ntimeConsuming:");
        stringBuffer.append(this.f60270h);
        stringBuffer.append("\r\nresName:");
        stringBuffer.append(this.f60271i);
        return stringBuffer.toString();
    }
}
