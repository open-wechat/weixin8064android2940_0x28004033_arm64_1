package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class ImageFastEntryDetectStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55626d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55627e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f55628f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f55629g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55630h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f55631i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f55632j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55633k = "";

    @Override // ql3.a
    public int g() {
        return 19776;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55626d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55627e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55628f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55629g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55630h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55631i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55632j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55633k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpenPictureTime:");
        stringBuffer.append(this.f55626d);
        stringBuffer.append("\r\nOpenPictureType:");
        stringBuffer.append(this.f55627e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f55628f);
        stringBuffer.append("\r\nExposeIconTime:");
        stringBuffer.append(this.f55629g);
        stringBuffer.append("\r\nPictureConcluding:");
        stringBuffer.append(this.f55630h);
        stringBuffer.append("\r\nIconType:");
        stringBuffer.append(this.f55631i);
        stringBuffer.append("\r\nFileID:");
        stringBuffer.append(this.f55632j);
        stringBuffer.append("\r\nAesKey:");
        stringBuffer.append(this.f55633k);
        return stringBuffer.toString();
    }
}
