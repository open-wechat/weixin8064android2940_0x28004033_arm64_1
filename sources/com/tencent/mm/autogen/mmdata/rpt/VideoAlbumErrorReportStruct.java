package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class VideoAlbumErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58628d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58629e;

    /* renamed from: f, reason: collision with root package name */
    public long f58630f;

    @Override // ql3.a
    public int g() {
        return 24979;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58628d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58629e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58630f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToUsername:");
        stringBuffer.append(this.f58628d);
        stringBuffer.append("\r\nReason:");
        stringBuffer.append(this.f58629e);
        stringBuffer.append("\r\nReasonDetail:");
        stringBuffer.append(this.f58630f);
        return stringBuffer.toString();
    }

    public VideoAlbumErrorReportStruct p(String str) {
        this.f58628d = b("ToUsername", str, true);
        return this;
    }
}
