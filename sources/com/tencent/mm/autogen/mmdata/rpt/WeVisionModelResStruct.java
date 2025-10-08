package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class WeVisionModelResStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f60019d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f60020e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60021f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f60022g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f60023h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f60024i = 0;

    @Override // ql3.a
    public int g() {
        return 24501;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60019d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f60020e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60021f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60022g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60023h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60024i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppSDKVersion:");
        stringBuffer.append(this.f60019d);
        stringBuffer.append("\r\nConfigSDKVersion:0\r\nConfigVersion:0\r\nModelList:");
        stringBuffer.append(this.f60020e);
        stringBuffer.append("\r\nInvalidModelList:");
        stringBuffer.append(this.f60021f);
        stringBuffer.append("\r\nConfigFileVersion:0\r\nAction:");
        stringBuffer.append(this.f60022g);
        stringBuffer.append("\r\nCgiModelList:");
        stringBuffer.append(this.f60023h);
        stringBuffer.append("\r\nffeversion:");
        stringBuffer.append(this.f60024i);
        return stringBuffer.toString();
    }
}
