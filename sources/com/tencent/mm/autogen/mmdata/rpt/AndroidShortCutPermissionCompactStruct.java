package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AndroidShortCutPermissionCompactStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52424d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f52425e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f52426f;

    /* renamed from: g, reason: collision with root package name */
    public int f52427g;

    @Override // ql3.a
    public int g() {
        return 29057;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52424d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52425e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52426f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52427g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f52424d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f52425e);
        stringBuffer.append("\r\nPermissionStatus:");
        stringBuffer.append(this.f52426f);
        stringBuffer.append("\r\nCanJumpSettings:");
        stringBuffer.append(this.f52427g);
        return stringBuffer.toString();
    }
}
