package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MagicBootsPkgRecordStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56158d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56159e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56160f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56161g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f56162h;

    /* renamed from: i, reason: collision with root package name */
    public long f56163i;

    /* renamed from: j, reason: collision with root package name */
    public long f56164j;

    /* renamed from: k, reason: collision with root package name */
    public long f56165k;

    @Override // ql3.a
    public int g() {
        return 27831;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56158d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56159e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56160f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56161g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56162h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56163i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56164j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56165k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PkgId:");
        stringBuffer.append(this.f56158d);
        stringBuffer.append("\r\nBaseId:");
        stringBuffer.append(this.f56159e);
        stringBuffer.append("\r\nVersion:");
        stringBuffer.append(this.f56160f);
        stringBuffer.append("\r\nMd5:");
        stringBuffer.append(this.f56161g);
        stringBuffer.append("\r\nFileExist:");
        stringBuffer.append(this.f56162h);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56163i);
        stringBuffer.append("\r\nState:");
        stringBuffer.append(this.f56164j);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f56165k);
        return stringBuffer.toString();
    }
}
