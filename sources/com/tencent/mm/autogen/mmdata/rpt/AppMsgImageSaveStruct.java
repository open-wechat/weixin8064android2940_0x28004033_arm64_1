package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AppMsgImageSaveStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52596d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52597e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f52598f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f52599g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f52600h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f52601i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f52602j = "";

    @Override // ql3.a
    public int g() {
        return 30503;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52596d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52597e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52598f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52599g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52600h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52601i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52602j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f52596d);
        stringBuffer.append("\r\nSaveTimeStamp:0\r\nCurrentAppId:");
        stringBuffer.append(this.f52597e);
        stringBuffer.append("\r\nCurrentPath:");
        stringBuffer.append(this.f52598f);
        stringBuffer.append("\r\nImageSrc:");
        stringBuffer.append(this.f52599g);
        stringBuffer.append("\r\nImageAppId:");
        stringBuffer.append(this.f52600h);
        stringBuffer.append("\r\nImagePath:");
        stringBuffer.append(this.f52601i);
        stringBuffer.append("\r\nImageKey:");
        stringBuffer.append(this.f52602j);
        return stringBuffer.toString();
    }
}
