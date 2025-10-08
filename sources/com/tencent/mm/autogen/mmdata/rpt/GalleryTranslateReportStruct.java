package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class GalleryTranslateReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55480d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55481e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55482f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f55483g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55484h = "";

    @Override // ql3.a
    public int g() {
        return 17055;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55480d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55481e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55482f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55483g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55484h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f55480d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55481e);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f55482f);
        stringBuffer.append("\r\nFileID:");
        stringBuffer.append(this.f55483g);
        stringBuffer.append("\r\nAesKey:");
        stringBuffer.append(this.f55484h);
        return stringBuffer.toString();
    }

    public GalleryTranslateReportStruct p(String str) {
        this.f55484h = b("AesKey", str, true);
        return this;
    }

    public GalleryTranslateReportStruct q(String str) {
        this.f55483g = b("FileID", str, true);
        return this;
    }
}
