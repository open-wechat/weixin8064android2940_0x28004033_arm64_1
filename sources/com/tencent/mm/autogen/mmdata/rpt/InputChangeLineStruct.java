package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class InputChangeLineStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f55672h;

    /* renamed from: j, reason: collision with root package name */
    public long f55674j;

    /* renamed from: d, reason: collision with root package name */
    public long f55668d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55669e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55670f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f55671g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55673i = "";

    @Override // ql3.a
    public int g() {
        return 16112;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55668d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55669e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55670f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55671g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55672h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55673i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55674j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f55668d);
        stringBuffer.append("\r\nsubScene:0\r\nhasText:");
        stringBuffer.append(this.f55669e);
        stringBuffer.append("\r\nsubSceneNote:0\r\nbuttonType:");
        stringBuffer.append(this.f55670f);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f55671g);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55672h);
        stringBuffer.append("\r\nMenuList:");
        stringBuffer.append(this.f55673i);
        stringBuffer.append("\r\nPasteType:");
        stringBuffer.append(this.f55674j);
        return stringBuffer.toString();
    }
}
